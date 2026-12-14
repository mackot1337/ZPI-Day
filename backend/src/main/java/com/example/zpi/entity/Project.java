package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "projekt")
public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_projektu")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_zespolu", nullable = false, unique = true)
    private Team team;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_zpiday", nullable = false)
    private ZpiDay zpiDay;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_opiekuna", nullable = false)
    private Supervisor supervisor;

    @Column(name = "temat", nullable = false)
    private String topic;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<Material> materials = new ArrayList<>();
}
