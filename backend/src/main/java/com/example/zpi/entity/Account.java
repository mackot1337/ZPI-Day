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
@Table(name = "konto")
public class Account {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_konta")
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "id_osoby", nullable = false, unique = true)
    private Person person;

    @Column(name = "login", nullable = false, unique = true)
    private String login;

    @Column(name = "haslo", nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(name = "rola", nullable = false)
    private AccountRole accountRole;
}
