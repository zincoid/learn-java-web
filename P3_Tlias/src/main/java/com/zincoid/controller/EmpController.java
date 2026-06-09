package com.zincoid.controller;

import com.zincoid.pojo.Emp;
import com.zincoid.pojo.EmpQueryParam;
import com.zincoid.pojo.PageResult;
import com.zincoid.pojo.Result;
import com.zincoid.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Slf4j
@RequestMapping("/emps")
@RestController
public class EmpController
{
    @Autowired
    private EmpService empService;

    /**
     * 员工列表
     */
    @GetMapping
    public Result page(
            // @RequestParam(defaultValue = "1") Integer page,  // 缺省值
            // @RequestParam(defaultValue = "10") Integer pageSize,
            // String name, Integer gender,
            // @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,  // 时间格式化
            // @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end
            EmpQueryParam param  // 优化封装参数
    ) {
        log.info("[EmpController] 获取员工列表...");
        // PageResult<Emp> pageResult = empService.page(page, pageSize);  // 简单分页
        // PageResult<Emp> pageResult = empService.page(page, pageSize, name, gender, begin, end);  // 条件分页
        PageResult<Emp> pageResult = empService.page(param);  // 优化分页
        return Result.success(pageResult);
    }

    /**
     * 新增员工
     */
    @PostMapping
    public Result add(@RequestBody Emp emp) {
        log.info("[EmpController] 新增员工 - {}", emp);
        empService.add(emp);
        return Result.success();
    }

    /* === 请求列表参数接收方法 === */

    // /**
    //  * 删除员工 (数组)
    //  */
    // @DeleteMapping
    // public Result delete(Integer[] ids) {
    //     log.info("[EmpController] 删除员工 - {}", Arrays.toString(ids));
    //     return Result.success();
    // }

    /**
     * 删除员工 (列表)
     */
    @DeleteMapping
    public Result delete(@RequestParam List<Integer> ids) {
        log.info("[EmpController] 删除员工 - {}", ids);
        empService.delete(ids);
        return Result.success();
    }

    /* ======================== */

    /**
     * 查询员工
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {
        log.info("[EmpController] 查询员工 - {}", id);
        Emp emp = empService.getInfo(id);
        return Result.success(emp);
    }

    /**
     * 修改员工
     */
    @PutMapping
    public Result update(@RequestBody Emp emp) {
        log.info("[EmpController] 修改员工 - {}", emp);
        empService.update(emp);
        return Result.success();
    }
}
