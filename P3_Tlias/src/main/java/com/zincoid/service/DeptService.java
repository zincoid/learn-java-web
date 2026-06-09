package com.zincoid.service;

import com.zincoid.pojo.Dept;

import java.util.List;

public interface DeptService
{
    List<Dept> findAll();

    void deleteById(Integer id);

    void add(Dept dept);

    Dept getById(Integer id);

    void update(Dept dept);
}
