package com.alok.insurance_policy_management.controller;

import com.alok.insurance_policy_management.entity.Purchase;
import com.alok.insurance_policy_management.service.PurchaseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/purchase")
@CrossOrigin("*")
public class PurchaseController {

    @Autowired
    private PurchaseService purchaseService;

    @PostMapping("/{userId}/{policyId}")
    public Purchase buyPolicy(
            @PathVariable Long userId,
            @PathVariable Long policyId) {

        return purchaseService.buyPolicy(userId, policyId);
    }

    @GetMapping("/{userId}")
    public List<Purchase> getUserPolicies(
            @PathVariable Long userId) {

        return purchaseService.getUserPolicies(userId);
    }
}