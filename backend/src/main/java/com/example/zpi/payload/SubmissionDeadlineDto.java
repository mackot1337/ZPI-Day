package com.example.zpi.payload;

import com.example.zpi.entity.MaterialType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SubmissionDeadlineDto {
    private Long deadlineId;
    private Long zpiDayId;
    private MaterialType materialType;
    private LocalDateTime deadline;
}
