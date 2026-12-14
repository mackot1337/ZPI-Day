package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "opiekun")
public class Supervisor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_opiekuna")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_osoby", nullable = false, unique = true)
    private Person person;
}
