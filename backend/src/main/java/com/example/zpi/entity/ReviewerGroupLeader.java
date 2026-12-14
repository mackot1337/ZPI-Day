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
@Table(name = "lidergrupyrecenzentow")
public class ReviewerGroupLeader {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_lidera")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_osoby", nullable = false, unique = true)
    private Person person;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_grupy", nullable = false, unique = true)
    private ReviewerGroup reviewerGroup;
}
