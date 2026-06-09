package com.zincoid.mapper;

import com.zincoid.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper  // 运行时自动创建实现类(代理)对象并注入到IOC容器中
public interface UserMapper
{
    @Select("select * from user")
    public List<User> findAll();

    @Delete("delete from user where id = #{id}")
    public Integer deleteById(int id);

    @Insert("insert into user(username, password) values (#{username}, #{password})")
    public void insert(User user);

    @Update("update user set username = #{username}, password = #{password} where id = #{id}")
    public void update(User user);

    // 单参数或官方骨架SpringBoot项目可以不用@Param - 父工程Maven的compile插件配置保留参数名
    @Select("select * from user where username = #{username} and password = #{password}")
    public User findByUsernameAndPassword(@Param("username") String username, @Param("password") String password);

    public List<User> findAllByXml();  // Idea MyBatisX插件 报错混乱
}
