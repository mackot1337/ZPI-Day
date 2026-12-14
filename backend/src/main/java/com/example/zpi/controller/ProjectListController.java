package com.example.zpi.controller;

import com.example.zpi.payload.ProjectListDto;
import com.example.zpi.service.ProjectListService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/editions/{zpiDayId}/projects")
public class ProjectListController {

    private final ProjectListService projectListService;

    public ProjectListController(ProjectListService projectListService) {
        this.projectListService = projectListService;
    }

    @GetMapping
    public ResponseEntity<ProjectListDto> getProjectList(@PathVariable Long zpiDayId) {
        ProjectListDto list = projectListService.getProjectList(zpiDayId);
        return new ResponseEntity<>(list, HttpStatus.OK);
    }
}
