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
@Table(name = "koordynatorzpiday")
public class Coordinator {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_koordynatora")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_osoby", nullable = false, unique = true)
    private Person person;

}
