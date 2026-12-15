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
@Table(name = "zasada")
public class Rule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_zasady")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_zpiday", nullable = false)
    private ZpiDay zpiDay;

    @Column(name = "tresc", nullable = false, columnDefinition = "text")
    private String content;
}
