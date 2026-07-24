package com.alok.insurance_policy_management.service;

import com.alok.insurance_policy_management.entity.Claim;
import com.alok.insurance_policy_management.repository.ClaimRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClaimService {

    private final ClaimRepository repo;

    public ClaimService(ClaimRepository repo){
        this.repo = repo;
    }

    public Claim save(Claim claim){
        claim.setStatus("PENDING");
        return repo.save(claim);
    }

    public List<Claim> getAll(){
        return repo.findAll();
    }

    public Claim approveClaim(Long id){

        Claim claim = repo.findById(id).orElseThrow();

        claim.setStatus("APPROVED");

        return repo.save(claim);
    }

    public Claim rejectClaim(Long id){

        Claim claim = repo.findById(id).orElseThrow();

        claim.setStatus("REJECTED");

        return repo.save(claim);
    }

    public List<Claim> getClaimsByUser(Long userId){
        return repo.findByUserId(userId);
    }

    public List<Claim> getClaimsByStatus(String status){
        return repo.findByStatus(status);
    }
}