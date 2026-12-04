package com.sharecare.sharecare.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;


@Entity
@Table(name="users")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name="email", nullable = false, unique = true)
    private String email;

    @Column(name="name", nullable = false, unique = true)
    private String name;

    @CreationTimestamp
    @Column(name="created_at",insertable = false, updatable = false)
    private LocalDateTime createdAt;


    private String password;



}
