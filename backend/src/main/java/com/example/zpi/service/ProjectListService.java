package com.example.zpi.service;

import com.example.zpi.payload.ProjectListDto;

public interface ProjectListService {
    ProjectListDto getProjectList(Long zpiDayId);
}
