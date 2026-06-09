package com.zincoid.mapper;

import com.zincoid.pojo.Emp;
import com.zincoid.pojo.EmpQueryParam;
import org.apache.ibatis.annotations.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Mapper
public interface EmpMapper
{
    @Select("select count(*) from emp")
    public Long count();

    /* === 分页查询 === */

    // 方法1 原始方法
    // @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id " +
    //         "order by e.update_time desc limit #{skip}, #{limit}")
    // public List<Emp> list(Integer skip, Integer limit);

    // 方法2 PageHelper
    // @Select("select e.*, d.name deptName from emp e left join dept d on e.dept_id = d.id order by e.update_time desc")
    // public List<Emp> list();

    /* =============== */

    // public List<Emp> list(String name, Integer gender, LocalDate begin, LocalDate end);

    public List<Emp> list(EmpQueryParam param);

    @Options(useGeneratedKeys = true, keyProperty = "id")  // 设置主键回填 - 补上emp实体id字段
    @Insert("insert into emp(username, name, gender, phone, job, salary, image, entry_date, dept_id, create_time, update_time) " +
            "values (#{username}, #{name}, #{gender}, #{phone}, #{job}, #{salary}, #{image}, #{entryDate}, #{deptId}, #{createTime}, #{updateTime})")
    void add(Emp emp);

    void deleteByIds(List<Integer> ids);

    // @Select("select * from emp where id = #{id}")
    // Emp getWithoutExprById(Integer id);

    Emp getById(Integer id);

    void updateById(Emp emp);

    @MapKey("pos")  // 插件报错混乱
    List<Map<String, Object>> countEmpJobs();

    @MapKey("name")  // 插件报错混乱
    List<Map<String, Object>> countEmpGenders();

    @Select("select * from emp where username = #{username} and password = #{password}")
    Emp getByUsernameAndPassword(String username, String password);
}
