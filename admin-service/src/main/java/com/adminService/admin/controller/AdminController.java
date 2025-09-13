package com.adminService.admin.controller;


import com.adminService.admin.dto.AdminRequest;
import com.adminService.admin.dto.AdminResponse;
import com.adminService.admin.entities.Admin;
import com.adminService.admin.service.AdminService;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final AdminService adminService;
    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/admin-service/src/main/resources/static";
    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }

    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public Admin addAdmin(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam(value = "image",  required = false) MultipartFile image) throws IOException {

        String imageFileName = "default-image.png";

        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {
                imageFileName = adminService.saveImage(image);
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }
        AdminRequest adminRequest = new AdminRequest(firstName, lastName, email, password, imageFileName);

        return adminService.addAdmin(adminRequest);

    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<AdminResponse> getAllAdmins() {
        return adminService.getAllAdmins();
    }

    @PutMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public Admin updateAdmin(
            @PathVariable UUID id,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam(value = "image",  required = false) MultipartFile image) throws IOException {

        AdminResponse existingAdmin = adminService.getAdminById(id);

        String currentImage = existingAdmin.getImage();
        String newImageFileName = currentImage;

        // Handle the image upload logic
        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {
                // Check if the image is different
                if (!currentImage.equals("default-image.png")) {
                    adminService.deleteImage(currentImage); // Delete the old image
                }
                newImageFileName = adminService.saveImage(image); // Save the new image
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }
        AdminRequest adminRequest = new AdminRequest();
        adminRequest.setEmail(email);
        adminRequest.setFirstName(firstName);
        adminRequest.setLastName(lastName);
        adminRequest.setPassword(password);
        adminRequest.setImage(newImageFileName);

        return adminService.addAdmin(adminRequest);
    }

    public boolean isValidImage(MultipartFile image) {

        String contentType = image.getContentType();
        return contentType != null && contentType.startsWith("image/");
    }


}
