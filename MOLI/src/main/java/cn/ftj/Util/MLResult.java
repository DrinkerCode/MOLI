package cn.ftj.Util;

import lombok.Data;
import lombok.experimental.Accessors;
import java.io.Serializable;
import java.time.Instant;

/**
 * 统一响应结果封装类
 * @param <T> 数据类型
 */
@Data
@Accessors(chain = true)
public class MLResult<T> implements Serializable {
    // 状态码
    private Integer code;
    // 响应消息
    private String msg;
    // 响应数据
    private T data;
    // 时间戳
    private Instant timestamp = Instant.now();
    // 分页信息-总条数
    private Long total;

    // 快速创建成功结果
    public static <T> MLResult<T> success() {
        return new MLResult<T>()
                .setCode(HttpStatus.OK.getCode())
                .setMsg(HttpStatus.OK.getMsg());
    }

    // 成功结果带数据
    public static <T> MLResult<T> success(T data) {
        return (MLResult<T>) success().setData(data);
    }

    // 成功结果带消息和数据
    public static <T> MLResult<T> success(String msg, T data) {
        return success(data).setMsg(msg);
    }

    // 快速创建失败结果
    public static <T> MLResult<T> fail() {
        return new MLResult<T>()
                .setCode(HttpStatus.ERROR.getCode())
                .setMsg(HttpStatus.ERROR.getMsg());
    }

    // 自定义错误消息
    public static <T> MLResult<T> fail(String msg) {
        return (MLResult<T>) fail().setMsg(msg);
    }

    // 自定义错误码和消息
    public static <T> MLResult<T> fail(Integer code, String msg) {
        return new MLResult<T>().setCode(code).setMsg(msg);
    }

    // 链式设置分页信息
    public MLResult<T> page(Long total) {
        this.total = total;
        return this;
    }

    // 常用HTTP状态码枚举
    public enum HttpStatus {
        OK(200, "操作成功"),
        CREATED(201, "创建成功"),
        BAD_REQUEST(400, "请求参数错误"),
        UNAUTHORIZED(401, "未授权访问"),
        FORBIDDEN(403, "禁止访问"),
        NOT_FOUND(404, "资源未找到"),
        ERROR(500, "系统异常");

        private final Integer code;
        private final String msg;

        HttpStatus(Integer code, String msg) {
            this.code = code;
            this.msg = msg;
        }

        public Integer getCode() {
            return code;
        }

        public String getMsg() {
            return msg;
        }
    }
}