package com.example.zpi.payload;

import com.example.zpi.entity.ProjectCardStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ProjectListItemDto {
    private Long projectId;
    private String topic;
    private String team;
    private String supervisor;
    private ProjectCardStatus cardStatus;
}
