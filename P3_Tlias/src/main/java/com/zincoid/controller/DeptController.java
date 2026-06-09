package com.zincoid.controller;

import com.zincoid.anno.Log;
import com.zincoid.pojo.Dept;
import com.zincoid.pojo.Result;
import com.zincoid.service.DeptService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RequestMapping("/depts")
@RestController
public class DeptController
{
    @Autowired
    private DeptService deptService;

    /**
     * 部门列表
     */
    @GetMapping  // @RequestMapping(method = RequestMethod.GET)
    public Result list() {
        log.info("[DeptController] 获取部门列表...");
        List<Dept> deptList = deptService.findAll();
        return Result.success(deptList);
    }

    /* === 简单参数接收 === */

    // /**
    //  * 删除部门 (方法1 HttpServletRequest)
    //  */
    // @DeleteMapping
    // public Result delete(HttpServletRequest request) {
    //     String idStr = request.getParameter("id");
    //     int id = Integer.parseInt(idStr);
    //     log.info("[DeptController] 删除部门 - id={}", id);
    //     deptService.deleteById(id);
    //     return Result.success();
    // }

    // /**
    //  * 删除部门 (方法2 @RequestParam)
    //  */
    // @DeleteMapping
    // public Result delete(@RequestParam(value = "id", required = false) Integer deptId) {
    //     log.info("[DeptController] 删除部门 - id={}", id);
    //     deptService.deleteById(deptId);
    //     return Result.success();
    // }

    /**
     * 删除部门 (方法3 直接接收)
     */
    @Log
    @DeleteMapping
    public Result delete(Integer id) {
        log.info("[DeptController] 删除部门 - id={}", id);
        deptService.deleteById(id);
        return Result.success();
    }

    /* ================== */

    /* === JSON参数接收 === */

    /**
     * 新增部门
     */
    @Log
    @PostMapping
    public Result add(@RequestBody Dept dept) {
        log.info("[DeptController] 新增部门 - {}", dept);
        deptService.add(dept);
        return Result.success();
    }

    /* =================== */

    /* === 路径参数接收 === */

    /**
     * 查询部门
     */
    @GetMapping("/{id}")
    public Result getInfo(@PathVariable Integer id) {  // @PathVariable("id") Integer deptId
        log.info("[DeptController] 查询部门 - id={}", id);
        Dept dept = deptService.getById(id);
        return Result.success(dept);
    }

    /* ================== */

    /**
     * 修改部门
     */
    @Log
    @PutMapping
    public Result update(@RequestBody Dept dept) {
        log.info("[DeptController] 修改部门 - {}", dept);
        deptService.update(dept);
        return Result.success();
    }
}
