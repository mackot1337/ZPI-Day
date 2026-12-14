package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "zpiday")
public class ZpiDay {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zpiday")
    private Long id;

    @Column(name = "data", nullable = false)
    private LocalDate date;
}
