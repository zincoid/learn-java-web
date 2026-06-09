package com.zincoid.mapper;

import com.zincoid.pojo.EmpExpr;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface EmpExprMapper
{
    void addBatch(List<EmpExpr> exprList);

    void deleteByEmpIds(List<Integer> empIds);

    // @Select("select * from emp_expr where emp_id = #{id}")
    // List<EmpExpr> listByEmpId(Integer id);
}
