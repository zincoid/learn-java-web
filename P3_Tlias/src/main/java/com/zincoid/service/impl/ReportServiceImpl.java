package com.zincoid.service.impl;

import com.zincoid.mapper.EmpMapper;
import com.zincoid.pojo.JobOption;
import com.zincoid.service.ReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ReportServiceImpl implements ReportService
{
    @Autowired
    private EmpMapper empMapper;

    @Override
    public JobOption getEmpJobData() {
        List<Map<String, Object>> jobCounts = empMapper.countEmpJobs();
        List<Object> jobList = jobCounts.stream().map(dataMap -> dataMap.get("pos")).toList();
        List<Object> dataList = jobCounts.stream().map(dataMap -> dataMap.get("num")).toList();
        return new JobOption(jobList, dataList);
    }

    @Override
    public List<Map<String, Object>> getEmpGenderData() {
        return empMapper.countEmpGenders();
    }
}
