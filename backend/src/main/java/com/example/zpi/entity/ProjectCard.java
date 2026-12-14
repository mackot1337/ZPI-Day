package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "fiszka")
public class ProjectCard {

    @Id
    @Column(name = "id_materialu")
    private Long id;

    @OneToOne(optional = false)
    @MapsId
    @JoinColumn(name = "id_materialu")
    private Material material;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_opiekuna", nullable = false)
    private Supervisor supervisor;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ProjectCardStatus status = ProjectCardStatus.DO_WERYFIKACJI;
}
