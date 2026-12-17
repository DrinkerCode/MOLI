package cn.ftj.Entity;

import cn.ftj.Enum.gender;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import lombok.Data;
import lombok.experimental.Accessors;

import java.time.LocalDateTime;
import java.util.Date;

/**
 * @Author Thaddock
 * @Data 2025/5/9 16:39
 **/
@Data
@Accessors(chain = true)
@TableName("users")
@ApiModel(value = "用户实体")
public class User {

    @TableId(value = "user_id", type = IdType.AUTO)
    private String userId;

    @TableField("userName")
    private String userName;

    @TableField("password")
    private String password;

    @TableField("gender")
    private gender gender;

    @TableField("avatar")
    private byte[] avatar;

    @TableField("address")
    private String phone;

    @TableField("address")
    private String address;

    @TableField("anniversaryData")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date anniversaryData;

    @TableField("createdAt")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime created_at;
}
