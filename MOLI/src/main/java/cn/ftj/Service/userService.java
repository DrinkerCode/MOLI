package cn.ftj.Service;

import cn.ftj.Dao.MapperImpl.userDaoImpl;
import cn.ftj.Entity.User;
import cn.ftj.Enum.gender;
import cn.ftj.Util.BaseUtil.StringUtil;
import cn.ftj.Util.MLResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * @Author Thaddock
 * @Data 2025/5/9 16:55
 **/
@Service
public class userService {
    @Autowired
    userDaoImpl userService;

    /**
     * @description: 注册新用户
     * @date: 2025/5/9 17:11
     * @param: [user]
     * @return: cn.ftj.Util.MLResult
     **/
    public MLResult RegisterUser(User user){
        if(StringUtil.isEmpty(user.getUserId())){
            user.setUserId(StringUtil.getUUID());
        }

        if (StringUtil.isEmpty(user.getPassword())){
            return MLResult.fail("密码不可为空");
        }
        if (StringUtil.isNotEmpty(user.getUserName())){
            return MLResult.fail("用户名不可为空");
        }
        if (StringUtil.isNotEmpty(user.getPhone())){
            return MLResult.fail("电话不可为空");
        }
        if (StringUtil.isNotEmpty(user.getAnniversaryData())){
            return MLResult.fail("纪念日不可为空");
        }
        if (StringUtil.isNotEmpty(user.getGender())){
            user.setGender(gender.其他);
        }
        LocalDateTime now = LocalDateTime.now();
        user.setCreated_at(now);

        if (userService.save(user)){
            return MLResult.success(user).setMsg("注册成功");
        }

        return MLResult.fail("未知失败");

    }



}
