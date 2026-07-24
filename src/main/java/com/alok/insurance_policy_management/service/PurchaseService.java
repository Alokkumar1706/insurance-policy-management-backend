package com.alok.insurance_policy_management.service;

import com.alok.insurance_policy_management.entity.Policy;
import com.alok.insurance_policy_management.entity.Purchase;
import com.alok.insurance_policy_management.entity.User;
import com.alok.insurance_policy_management.repository.PolicyRepository;
import com.alok.insurance_policy_management.repository.PurchaseRepository;
import com.alok.insurance_policy_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PurchaseService {

    @Autowired
    private PurchaseRepository purchaseRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PolicyRepository policyRepository;

    public Purchase buyPolicy(Long userId, Long policyId) {

        User user = userRepository.findById(userId).orElseThrow();
        Policy policy = policyRepository.findById(policyId).orElseThrow();

        Purchase purchase = new Purchase();
        purchase.setUser(user);
        purchase.setPolicy(policy);
        purchase.setPurchaseDate(LocalDate.now());

        return purchaseRepository.save(purchase);
    }

    public List<Purchase> getUserPolicies(Long userId) {
        return purchaseRepository.findByUserId(userId);
    }
}