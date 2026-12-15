package com.example.zpi.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "terminoddania", uniqueConstraints = @UniqueConstraint(columnNames = {"id_zpiday", "rodzaj_materialu"}))
public class SubmissionDeadline {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_terminu")
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "id_zpiday", nullable = false)
    private ZpiDay zpiDay;

    @Column(name = "data_oddania", nullable = false)
    private LocalDateTime deadline;

    @Enumerated(EnumType.STRING)
    @Column(name = "rodzaj_materialu", nullable = false)
    private MaterialType materialType;
}
