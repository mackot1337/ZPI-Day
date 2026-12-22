package com.example.zpi.service.Impl;

import com.example.zpi.entity.DisplayForm;
import com.example.zpi.entity.LeaderDecision;
import com.example.zpi.entity.Program;
import com.example.zpi.entity.ProgramEvent;
import com.example.zpi.entity.Project;
import com.example.zpi.exception.ReadFailedException;
import com.example.zpi.exception.ResourceNotFoundException;
import com.example.zpi.exception.RuleViolationException;
import com.example.zpi.payload.DayProgramDto;
import com.example.zpi.repository.CoordinatorRepository;
import com.example.zpi.repository.LeaderDecisionRepository;
import com.example.zpi.repository.ProgramEventRepository;
import com.example.zpi.repository.ProgramRepository;
import com.example.zpi.repository.ProjectRepository;
import com.example.zpi.service.DayProgramService;

import lombok.RequiredArgsConstructor;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DayProgramServiceImpl implements DayProgramService {

    private static final String READ_ERROR = "Nie udało się odczytać projektów, decyzji lidera i programu. Otwórz układanie programu ponownie.";
    private static final String SAVE_ERROR = "Nie udało się zapisać wydarzenia.";
    private static final DateTimeFormatter DAY = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private static final DateTimeFormatter TIME = DateTimeFormatter.ofPattern("HH:mm");

    private final ProjectRepository projectRepository;
    private final ProgramRepository programRepository;
    private final ProgramEventRepository programEventRepository;
    private final LeaderDecisionRepository leaderDecisionRepository;
    private final CoordinatorRepository coordinatorRepository;

    @Override
    @Transactional(readOnly = true)
    public DayProgramDto getDayProgram(Long zpiDayId) {
        try {
            return load(zpiDayId);
        } catch (DataAccessException e) {
            throw new ReadFailedException(READ_ERROR);
        }
    }

    @Override
    @Transactional
    public DayProgramDto addEvent(Long zpiDayId, DayProgramDto.Request request, Long personId) {
        DayProgramDto current = getDayProgram(zpiDayId);
        List<String> errors = validate(request, current);
        if (!errors.isEmpty()) {
            throw new RuleViolationException(errors);
        }

        Program program = programRepository.findByZpiDay_Id(zpiDayId)
                .orElseThrow(() -> new ReadFailedException(READ_ERROR));
        ProgramEvent event = new ProgramEvent();
        event.setProgram(program);
        event.setProject(project(request.getProjectId()));
        event.setName(request.getName().trim());
        event.setStart(request.getStart());
        event.setEnd(request.getEnd());
        event.setDisplayForm(request.getDisplayForm());
        try {
            programEventRepository.save(event);
            coordinatorRepository.findByPersonId(personId).ifPresent(program::setCoordinator);
            return getDayProgram(zpiDayId);
        } catch (DataAccessException e) {
            throw new ReadFailedException(SAVE_ERROR);
        }
    }

    private DayProgramDto load(Long zpiDayId) {
        LocalDate date = projectRepository.findEditionDate(zpiDayId)
                .orElseThrow(() -> new ResourceNotFoundException("Edycja ZPI-Day", "id", zpiDayId));
        Program program = programRepository.findByZpiDay_Id(zpiDayId)
                .orElseThrow(() -> new ReadFailedException(READ_ERROR));

        DayProgramDto dto = new DayProgramDto();
        dto.setZpiDayId(zpiDayId);
        dto.setDate(date);
        dto.setProgramId(program.getId());
        dto.setDecisions(leaderDecisionRepository.findByProject_ZpiDay_IdOrderByProject_Team_NameAsc(zpiDayId).stream()
                .map(this::decision)
                .toList());
        dto.setEvents(programEventRepository.findByProgram_IdOrderByStartAsc(program.getId()).stream()
                .map(this::event)
                .toList());
        dto.setProjects(projectRepository.findByZpiDay_IdOrderByTeam_NameAsc(zpiDayId).stream()
                .map(this::project)
                .toList());
        return dto;
    }

    private List<String> validate(DayProgramDto.Request request, DayProgramDto current) {
        List<String> errors = new ArrayList<>();
        boolean bothTimes = request.getStart() != null && request.getEnd() != null;
        boolean timesOk = bothTimes && request.getEnd().isAfter(request.getStart());
        if (request.getName() == null || request.getName().isBlank()) {
            errors.add("Nazwa wydarzenia jest wymagana.");
        }
        if (request.getProjectId() != null && project(request.getProjectId(), current) == null) {
            errors.add("Projekt nie należy do ZPI-Day " + current.getDate().format(DAY) + ".");
        }
        if (request.getStart() == null) {
            errors.add("Data rozpoczęcia jest wymagana.");
        }
        if (request.getEnd() == null) {
            errors.add("Data zakończenia jest wymagana.");
        }
        if (bothTimes && !timesOk) {
            errors.add("Data zakończenia musi być późniejsza od daty rozpoczęcia.");
        }
        if (request.getDisplayForm() == null) {
            errors.add("Forma pokazu jest wymagana.");
        }
        if (request.getProjectId() != null && request.getDisplayForm() != null && taken(request, current)) {
            errors.add("Projekt ma już wydarzenie w tej formie pokazu.");
        }
        if (request.getDisplayForm() == DisplayForm.SCENA && timesOk) {
            for (DayProgramDto.Event existing : current.getEvents()) {
                if (existing.getDisplayForm() == DisplayForm.SCENA
                        && request.getStart().isBefore(existing.getEnd())
                        && existing.getStart().isBefore(request.getEnd())) {
                    errors.add(overlapMessage(existing));
                }
            }
        }
        return errors;
    }

    private DayProgramDto.ProjectOption project(Long projectId, DayProgramDto current) {
        if (projectId == null) {
            return null;
        }
        for (DayProgramDto.ProjectOption project : current.getProjects()) {
            if (project.getProjectId().equals(projectId)) {
                return project;
            }
        }
        return null;
    }

    private Project project(Long projectId) {
        if (projectId == null) {
            return null;
        }
        return projectRepository.findById(projectId).orElse(null);
    }

    private boolean taken(DayProgramDto.Request request, DayProgramDto current) {
        for (DayProgramDto.Event event : current.getEvents()) {
            if (request.getProjectId().equals(event.getProjectId()) && event.getDisplayForm() == request.getDisplayForm()) {
                return true;
            }
        }
        return false;
    }

    private String overlapMessage(DayProgramDto.Event event) {
        String range = event.getStart().format(TIME) + "–" + event.getEnd().format(TIME);
        String quoted = "„" + event.getName() + "”";
        if (event.getTeam() == null) {
            return "Wydarzenie na scenie nakłada się na " + quoted + " (" + range + ").";
        }
        return "Wydarzenie na scenie nakłada się na " + quoted + " zespołu " + event.getTeam() + " (" + range + ").";
    }

    private DayProgramDto.Decision decision(LeaderDecision decision) {
        DayProgramDto.Decision dto = new DayProgramDto.Decision();
        dto.setProjectId(decision.getProject().getId());
        dto.setTopic(decision.getProject().getTopic());
        dto.setTeam(decision.getProject().getTeam().getName());
        dto.setGrade(grade(decision.getGrade()));
        return dto;
    }

    private DayProgramDto.Event event(ProgramEvent event) {
        DayProgramDto.Event dto = new DayProgramDto.Event();
        dto.setEventId(event.getId());
        dto.setName(event.getName());
        dto.setStart(event.getStart());
        dto.setEnd(event.getEnd());
        dto.setDisplayForm(event.getDisplayForm());
        if (event.getProject() != null) {
            dto.setProjectId(event.getProject().getId());
            dto.setTeam(event.getProject().getTeam().getName());
        }
        return dto;
    }

    private DayProgramDto.ProjectOption project(Project project) {
        DayProgramDto.ProjectOption dto = new DayProgramDto.ProjectOption();
        dto.setProjectId(project.getId());
        dto.setTopic(project.getTopic());
        dto.setTeam(project.getTeam().getName());
        return dto;
    }

    private String grade(String stored) {
        if (stored != null && stored.startsWith("OCENA_")) {
            return stored.substring("OCENA_".length()).replace('_', '.');
        }
        return stored;
    }
}
