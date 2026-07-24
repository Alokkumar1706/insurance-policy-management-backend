package com.alok.insurance_policy_management.service;

import com.alok.insurance_policy_management.entity.Policy;
import com.alok.insurance_policy_management.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PolicyService {

    @Autowired
    private PolicyRepository policyRepository;

    public Policy savePolicy(Policy policy) {
        return policyRepository.save(policy);
    }
    public Policy getPolicyById(Long id) {
    return policyRepository
            .findById(id)
            .orElse(null);
}

public void deletePolicy(Long id) {
    policyRepository.deleteById(id);
}

    public List<Policy> getAllPolicies() {
        return policyRepository.findAll();
    }
}