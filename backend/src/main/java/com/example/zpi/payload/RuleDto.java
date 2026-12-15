package com.example.zpi.payload;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class RuleDto {
    private Long ruleId;
    private Long zpiDayId;
    private String content;
}
