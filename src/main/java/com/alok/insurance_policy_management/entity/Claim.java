package com.alok.insurance_policy_management.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="claims")
public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String claimReason;

    private String status; // PENDING, APPROVED, REJECTED

    private String documentPath;

    @ManyToOne
    private User user;

    @ManyToOne
    private Policy policy;
}