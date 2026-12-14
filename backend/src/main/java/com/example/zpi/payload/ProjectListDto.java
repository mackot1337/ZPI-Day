package com.example.zpi.payload;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectListDto {
    private Long zpiDayId;
    private LocalDate date;
    private boolean empty;
    private List<ProjectListItemDto> projects;
}
