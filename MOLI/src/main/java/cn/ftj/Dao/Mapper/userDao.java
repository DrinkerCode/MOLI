package cn.ftj.Dao.Mapper;

import cn.ftj.Entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface userDao extends BaseMapper<User> {
}
