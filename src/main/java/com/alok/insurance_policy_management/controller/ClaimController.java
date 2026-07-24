package com.alok.insurance_policy_management.controller;

import com.alok.insurance_policy_management.entity.Claim;
import com.alok.insurance_policy_management.service.ClaimService;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;

import java.util.List;

@RestController
@RequestMapping("/claim")
@CrossOrigin("*")
public class ClaimController {

    private final ClaimService service;

    public ClaimController(ClaimService service){
        this.service = service;
    }

    @PostMapping
    public Claim save(@RequestBody Claim claim){
        return service.save(claim);
    }

    @GetMapping
    public List<Claim> getAll(){
        return service.getAll();
    }

    @PutMapping("/approve/{id}")
    public Claim approve(@PathVariable Long id){
        return service.approveClaim(id);
    }

    @PutMapping("/reject/{id}")
    public Claim reject(@PathVariable Long id){
        return service.rejectClaim(id);
    }

    @GetMapping("/user/{userId}")
    public List<Claim> byUser(@PathVariable Long userId){
        return service.getClaimsByUser(userId);
    }

    @GetMapping("/status/{status}")
    public List<Claim> byStatus(@PathVariable String status){
        return service.getClaimsByStatus(status);
    }
    @GetMapping("/recent")
public List<Claim> recentClaims() {
    return service.getAll()
            .stream()
            .sorted((a, b) ->
                    b.getId().compareTo(a.getId()))
            .limit(5)
            .toList();
}
@PostMapping("/upload")
public String uploadFile(
        @RequestParam("file") MultipartFile file
) throws IOException {

    String uploadDir =
        System.getProperty("user.dir")
        + "/uploads/";
    File dir = new File(uploadDir);

    if (!dir.exists()) {
        dir.mkdirs();
    }

    String fileName =
            System.currentTimeMillis()
                    + "_"
                    + file.getOriginalFilename();

    file.transferTo(
            new File(uploadDir + fileName)
    );

    return fileName;
}
}