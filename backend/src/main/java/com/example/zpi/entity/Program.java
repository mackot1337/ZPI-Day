package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "program")
public class Program {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_programu")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_zpiday", nullable = false, unique = true)
    private ZpiDay zpiDay;

    @OneToOne
    @JoinColumn(name = "id_koordynatora", unique = true)
    private Coordinator coordinator;
}
