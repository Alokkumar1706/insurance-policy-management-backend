package com.alok.insurance_policy_management.controller;

import com.alok.insurance_policy_management.entity.User;
import com.alok.insurance_policy_management.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.Optional;

@RestController
@RequestMapping("/user")
@CrossOrigin("*")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/upload-photo/{id}")
    public User uploadPhoto(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file)
            throws IOException {

        Optional<User> optionalUser =
                userRepository.findById(id);

        if (optionalUser.isEmpty()) {
            throw new RuntimeException(
                    "User Not Found"
            );
        }

        User user = optionalUser.get();

        String uploadDir =
                System.getProperty("user.dir")
                        + File.separator
                        + "uploads"
                        + File.separator
                        + "profile";

        File dir = new File(uploadDir);

        if (!dir.exists()) {
            dir.mkdirs();
        }

        String fileName =
                System.currentTimeMillis()
                        + "_"
                        + file.getOriginalFilename();

        File destinationFile =
                new File(dir, fileName);

        System.out.println(
                "Saving file to : "
                        + destinationFile.getAbsolutePath()
        );

        file.transferTo(destinationFile);

        user.setProfilePhoto(fileName);

        return userRepository.save(user);
    }
}