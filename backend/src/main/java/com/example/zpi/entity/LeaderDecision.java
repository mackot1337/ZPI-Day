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
@Table(name = "decyzjalidera")
public class LeaderDecision {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_decyzji")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "id_lidera", nullable = false)
    private ReviewerGroupLeader leader;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_projektu", nullable = false, unique = true)
    private Project project;

    @Column(name = "wartosc", nullable = false)
    private String grade;

    @Enumerated(EnumType.STRING)
    @Column(name = "forma_pokazu", nullable = false)
    private DisplayForm displayForm;
}
