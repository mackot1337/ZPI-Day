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
@Table(name = "gruparecenzentow")
public class ReviewerGroup {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_grupy")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_zpiday", nullable = false, unique = true)
    private ZpiDay zpiDay;
}
