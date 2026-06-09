package com.zincoid.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.zincoid.mapper.EmpExprMapper;
import com.zincoid.mapper.EmpMapper;
import com.zincoid.pojo.*;
import com.zincoid.service.EmpLogService;
import com.zincoid.service.EmpService;
import com.zincoid.utils.JwtUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class EmpServiceImpl implements EmpService
{
    @Autowired
    private EmpMapper empMapper;
    @Autowired
    private EmpExprMapper empExprMapper;
    @Autowired
    private EmpLogService empLogService;

    /* === 分页查询 === */

    // 方法1 原始方法
    // @Override
    // public PageResult<Emp> page(Integer page, Integer pageSize) {
    //     Long total = empMapper.count();
    //     List<Emp> rows = empMapper.list((page - 1) * pageSize, pageSize);
    //     return new PageResult<>(total, rows);
    // }

    // 方法2 PageHelper
    // @Override
    // public PageResult<Emp> page(Integer page, Integer pageSize) {
    //     // 注意事项: 1. SQL结尾不能带分号; 2. 仅对第一个查询分页
    //     PageHelper.startPage(page, pageSize);
    //     List<Emp> empList = empMapper.list();
    //     Page<Emp> empPage = (Page<Emp>) empList;
    //     return new PageResult<>(empPage.getTotal(), empPage.getResult());
    // }

    /* =============== */

    // @Override
    // public PageResult<Emp> page(Integer page, Integer pageSize, String name, Integer gender, LocalDate begin, LocalDate end) {
    //     PageHelper.startPage(page, pageSize);
    //     List<Emp> empList = empMapper.list(name, gender, begin, end);
    //     Page<Emp> empPage = (Page<Emp>) empList;
    //     return new PageResult<>(empPage.getTotal(), empPage.getResult());
    // }

    @Override
    public PageResult<Emp> page(EmpQueryParam param) {
        PageHelper.startPage(param.getPage(), param.getPageSize());
        List<Emp> empList = empMapper.list(param);
        Page<Emp> empPage = (Page<Emp>) empList;
        return new PageResult<>(empPage.getTotal(), empPage.getResult());
    }

    @Transactional(rollbackFor = {Exception.class})  // 回滚所有异常
    // @Transactional  // 默认只回滚RuntimeException
    @Override
    public void add(Emp emp) {
        try {
            // 插入员工信息
            emp.setCreateTime(LocalDateTime.now());
            emp.setUpdateTime(LocalDateTime.now());
            empMapper.add(emp);

            // int test_rollback = 1 / 0;  // 测试事务回滚
            // throw new Exception("测试事务回滚");

            // 插入工作经历
            List<EmpExpr> exprList = emp.getExprList();
            if (!CollectionUtils.isEmpty(exprList)) {
                exprList.forEach(expr -> expr.setEmpId(emp.getId()));
                empExprMapper.addBatch(exprList);
            }
        } finally {
            empLogService.addLog(
                    new EmpLog(null, LocalDateTime.now(), "新增员工: " + emp)
            );
        }
    }

    @Override
    public void delete(List<Integer> ids) {
        empMapper.deleteByIds(ids);
        empExprMapper.deleteByEmpIds(ids);
    }

    @Override
    public Emp getInfo(Integer id) {
        // Emp emp = empMapper.getWithoutExprById(id);
        // emp.setExprList(empExprMapper.listByEmpId(id));
        // return emp;  // 两次查询
        return empMapper.getById(id);  // 单次查询 手动封装
    }

    @Transactional(rollbackFor = Exception.class)
    @Override
    public void update(Emp emp) {
        // 修改员工信息
        emp.setUpdateTime(LocalDateTime.now());
        empMapper.updateById(emp);
        // 删除工作经历
        empExprMapper.deleteByEmpIds(List.of(emp.getId()));
        // 插入工作经历
        if (!CollectionUtils.isEmpty(emp.getExprList())) {
            emp.getExprList().forEach(expr -> expr.setEmpId(emp.getId()));
            empExprMapper.addBatch(emp.getExprList());
        }
    }

    @Override
    public LoginInfo login(Emp emp) {
        Emp e = empMapper.getByUsernameAndPassword(emp.getUsername(), emp.getPassword());
        if (e == null)
            return null;
        Map<String, Object> claims = new HashMap<>();
        claims.put("id", e.getId());
        claims.put("username", e.getUsername());
        String token = JwtUtils.generateToken(claims);
        return new LoginInfo(e.getId(), e.getUsername(), e.getName(), token);
    }
}
