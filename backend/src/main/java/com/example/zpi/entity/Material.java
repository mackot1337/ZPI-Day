package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "material", uniqueConstraints = @UniqueConstraint(columnNames = {"id_projektu", "rodzaj"}))
public class Material {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_materialu")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_projektu", nullable = false)
    private Project project;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_studenta", nullable = false)
    private Student student;

    @Enumerated(EnumType.STRING)
    @Column(name = "rodzaj", nullable = false)
    private MaterialType type;

    @Column(name = "nazwa_pliku", nullable = false)
    private String fileName;

    @Column(name = "data_przeslania", nullable = false)
    private Instant submittedAt;

    @OneToOne(mappedBy = "material", cascade = CascadeType.ALL)
    private ProjectCard card;
}
