package com.example.zpi.payload;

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
public class RulesAndDeadlinesDto {
    private Long zpiDayId;
    private List<RuleDto> rules;
    private List<SubmissionDeadlineDto> deadlines;
    private LocalDate date;
}
