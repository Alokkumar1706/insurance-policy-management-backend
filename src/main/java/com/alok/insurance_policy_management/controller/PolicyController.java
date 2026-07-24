package com.alok.insurance_policy_management.controller;

import com.alok.insurance_policy_management.entity.Policy;
import com.alok.insurance_policy_management.service.PolicyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/policy")
@CrossOrigin("*")
public class PolicyController {

    @Autowired
    private PolicyService policyService;

    // Create Policy
    @PostMapping
    public Policy savePolicy(
            @RequestBody Policy policy) {

        return policyService.savePolicy(policy);
    }

    // Get All Policies
    @GetMapping
    public List<Policy> getAllPolicies() {

        return policyService.getAllPolicies();
    }

    // Get Policy By Id
    @GetMapping("/{id}")
    public Policy getPolicyById(
            @PathVariable Long id) {

        return policyService
                .getPolicyById(id);
    }

    // Update Policy
    @PutMapping("/{id}")
    public Policy updatePolicy(
            @PathVariable Long id,
            @RequestBody Policy policy) {

        policy.setId(id);

        return policyService
                .savePolicy(policy);
    }

    // Delete Policy
    @DeleteMapping("/{id}")
    public String deletePolicy(
            @PathVariable Long id) {

        policyService.deletePolicy(id);

        return "Policy Deleted Successfully";
    }
}