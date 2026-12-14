package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_studenta")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_osoby", nullable = false, unique = true)
    private Person person;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_zespolu", nullable = false)
    private Team team;
}
