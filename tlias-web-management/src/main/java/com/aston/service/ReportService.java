package com.aston.service;

import com.aston.pojo.JobOption;

import java.util.List;
import java.util.Map;
import java.util.Objects;

public interface ReportService {
    JobOption getEmpJobData();

    List<Map<String, Objects>> getEmpGenderData();
}
