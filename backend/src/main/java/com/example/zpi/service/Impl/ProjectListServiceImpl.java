package com.example.zpi.service.Impl;

import com.example.zpi.entity.MaterialType;
import com.example.zpi.exception.ResourceNotFoundException;
import com.example.zpi.payload.ProjectListDto;
import com.example.zpi.payload.ProjectListItemDto;
import com.example.zpi.repository.ProjectRepository;
import com.example.zpi.service.ProjectListService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProjectListServiceImpl implements ProjectListService {

    private final ProjectRepository projectRepository;

    @Override
    @Transactional(readOnly = true)
    public ProjectListDto getProjectList(Long zpiDayId) {
        LocalDate date = projectRepository.findEditionDate(zpiDayId)
                .orElseThrow(() -> new ResourceNotFoundException("Edycja ZPI-Day", "id", zpiDayId));

        List<ProjectListItemDto> projects = projectRepository.findForEdition(zpiDayId, MaterialType.FISZKA)
                .stream()
                .map(this::toDto)
                .toList();

        ProjectListDto list = new ProjectListDto();
        list.setZpiDayId(zpiDayId);
        list.setDate(date);
        list.setEmpty(projects.isEmpty());
        list.setProjects(projects);
        return list;
    }

    private ProjectListItemDto toDto(ProjectRepository.Row row) {
        ProjectListItemDto dto = new ProjectListItemDto();
        dto.setProjectId(row.getProjectId());
        dto.setTopic(row.getTopic());
        dto.setTeam(row.getTeam());
        dto.setSupervisor(supervisorName(row));
        dto.setCardStatus(row.getCardStatus());
        return dto;
    }

    private String supervisorName(ProjectRepository.Row row) {
        String fullName = row.getFirstName() + " " + row.getLastName();
        String title = row.getTitle();
        if (title == null || title.isBlank()) {
            return fullName;
        }
        return title.trim() + " " + fullName;
    }
}
