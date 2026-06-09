package com.zincoid.mapper;

import com.zincoid.pojo.Dept;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface DeptMapper
{
    /* === 数据封装 === */

    // 方式1 基于注解封装
    // @Results({
    //         @Result(column = "create_time", property = "createTime"),
    //         @Result(column = "update_time", property = "updateTime")
    // })
    // @Select("select * from dept order by update_time desc")
    // List<Dept> findAll();

    // 方式2 使用查询别名
    // @Select("select id, name, create_time createTime, update_time updateTime from dept order by update_time desc")
    // List<Dept> findAll();

    // 方式3 开启驼峰映射
    @Select("select * from dept order by update_time desc")
    List<Dept> findAll();

    /* =============== */

    @Delete("delete from dept where id = #{id}")
    void deleteById(Integer id);

    @Insert("insert into dept(name, create_time, update_time) values (#{name}, #{createTime}, #{updateTime})")
    void add(Dept dept);

    @Select("select * from dept where id = #{id}")
    Dept getById(Integer id);

    @Update("update dept set name = #{name}, update_time = #{updateTime} where id = #{id}")
    void update(Dept dept);
}
