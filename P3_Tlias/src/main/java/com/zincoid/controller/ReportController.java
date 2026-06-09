package com.zincoid.controller;

import com.zincoid.pojo.Result;
import com.zincoid.service.ReportService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/report")
@RestController
public class ReportController
{
    @Autowired
    private ReportService reportService;

    @GetMapping("/empJobData")
    public Result getEmpJobData() {
        log.info("[ReportController] 获取员工工作统计数据...");
        return Result.success(reportService.getEmpJobData());
    }

    @GetMapping("/empGenderData")
    public Result getEmpGenderData() {
        log.info("[ReportController] 获取员工性别统计数据...");
        return Result.success(reportService.getEmpGenderData());
    }
}
