package com.alok.insurance_policy_management.repository;

import com.alok.insurance_policy_management.entity.Policy;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PolicyRepository extends JpaRepository<Policy,Long> {
}