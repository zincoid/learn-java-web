package com.zincoid.service;

import com.zincoid.pojo.JobOption;

import java.util.List;
import java.util.Map;

public interface ReportService
{
    JobOption getEmpJobData();

    List<Map<String, Object>> getEmpGenderData();
}
