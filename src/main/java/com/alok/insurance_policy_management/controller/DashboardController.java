package com.alok.insurance_policy_management.controller;

import com.alok.insurance_policy_management.repository.*;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin("*")
public class DashboardController {

    private final UserRepository userRepo;
    private final PolicyRepository policyRepo;
    private final PurchaseRepository purchaseRepo;
    private final ClaimRepository claimRepo;

    public DashboardController(
            UserRepository userRepo,
            PolicyRepository policyRepo,
            PurchaseRepository purchaseRepo,
            ClaimRepository claimRepo) {

        this.userRepo = userRepo;
        this.policyRepo = policyRepo;
        this.purchaseRepo = purchaseRepo;
        this.claimRepo = claimRepo;
    }

    @GetMapping
    public Map<String,Object> dashboard() {

        Map<String,Object> data = new HashMap<>();

        data.put("totalUsers", userRepo.count());
        data.put("totalPolicies", policyRepo.count());
        data.put("totalPurchases", purchaseRepo.count());
        data.put("totalClaims", claimRepo.count());

        return data;
    }
}