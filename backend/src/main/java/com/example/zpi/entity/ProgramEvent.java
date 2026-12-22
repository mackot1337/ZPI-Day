package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "wydarzenieprogramu")
public class ProgramEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_wydarzenia")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_programu", nullable = false)
    private Program program;

    @ManyToOne
    @JoinColumn(name = "id_projektu")
    private Project project;

    @Column(name = "nazwa", nullable = false)
    private String name;

    @Column(name = "lokalizacja")
    private String location;

    @Column(name = "data_rozpoczecia", nullable = false)
    private LocalDateTime start;

    @Column(name = "data_zakonczenia", nullable = false)
    private LocalDateTime end;

    @Enumerated(EnumType.STRING)
    @Column(name = "forma_pokazu", nullable = false)
    private DisplayForm displayForm;
}
