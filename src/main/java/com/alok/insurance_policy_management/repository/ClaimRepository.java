package com.alok.insurance_policy_management.repository;

import com.alok.insurance_policy_management.entity.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClaimRepository extends JpaRepository<Claim, Long> {

    List<Claim> findByStatus(String status);

    List<Claim> findByUserId(Long userId);
}