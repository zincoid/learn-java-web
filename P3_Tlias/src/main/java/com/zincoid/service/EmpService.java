package com.zincoid.service;

import com.zincoid.pojo.Emp;
import com.zincoid.pojo.EmpQueryParam;
import com.zincoid.pojo.LoginInfo;
import com.zincoid.pojo.PageResult;

import java.time.LocalDate;
import java.util.List;

public interface EmpService
{
    // PageResult<Emp> page(Integer page, Integer pageSize);

    // PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end);

    PageResult<Emp> page(EmpQueryParam param);

    void add(Emp emp);

    void delete(List<Integer> ids);

    Emp getInfo(Integer id);

    void update(Emp emp);

    LoginInfo login(Emp emp);
}
