package com.alok.insurance_policy_management.controller;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/files")
@CrossOrigin("*")
public class FileController {

    // View PDF in Browser
    @GetMapping("/view/{fileName}")
    public ResponseEntity<Resource> viewFile(
            @PathVariable String fileName)
            throws MalformedURLException {

        Path path = Paths.get("uploads")
                .resolve(fileName);

        Resource resource =
                new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_TYPE,
                        "application/pdf"
                )
                .body(resource);
    }

    // Download PDF
    @GetMapping("/download/{fileName}")
    public ResponseEntity<Resource> downloadFile(
            @PathVariable String fileName)
            throws MalformedURLException {

        Path path = Paths.get("uploads")
                .resolve(fileName);

        Resource resource =
                new UrlResource(path.toUri());

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=\"" + fileName + "\""
                )
                .body(resource);
    }
    @GetMapping("/profile/{fileName}")
public ResponseEntity<Resource> viewProfileImage(
        @PathVariable String fileName)
        throws MalformedURLException {

    Path path = Paths.get("uploads/profile")
            .resolve(fileName);

    Resource resource =
            new UrlResource(path.toUri());

    return ResponseEntity.ok()
            .body(resource);
}
}