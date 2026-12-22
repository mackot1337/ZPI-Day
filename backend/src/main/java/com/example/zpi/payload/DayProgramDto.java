package com.example.zpi.payload;

import com.example.zpi.entity.DisplayForm;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DayProgramDto {
    private Long zpiDayId;
    private LocalDate date;
    private Long programId;
    private List<Decision> decisions;
    private List<Event> events;
    private List<ProjectOption> projects;

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Decision {
        private Long projectId;
        private String topic;
        private String team;
        private String grade;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Event {
        private Long eventId;
        private String name;
        private LocalDateTime start;
        private LocalDateTime end;
        private DisplayForm displayForm;
        private Long projectId;
        private String team;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ProjectOption {
        private Long projectId;
        private String topic;
        private String team;
    }

    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Request {
        private String name;
        private Long projectId;
        private LocalDateTime start;
        private LocalDateTime end;
        private DisplayForm displayForm;
    }
}
