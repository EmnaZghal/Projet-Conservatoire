package com.adminService.admin.service;

import com.adminService.admin.dao.AdminRepository;
import com.adminService.admin.dto.AdminRequest;
import com.adminService.admin.dto.AdminResponse;
import com.adminService.admin.entities.Admin;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class AdminService {

    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/admin-service/src/main/resources/static";

    private final AdminRepository adminRepository;

    public AdminService(AdminRepository adminRepository) {
        this.adminRepository = adminRepository;
    }

    public Admin addAdmin(AdminRequest adminRequest) {
        if(adminRepository.existsByEmail(adminRequest.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Admin admin = new Admin(
                adminRequest.getFirstName(),
                adminRequest.getLastName(),
                adminRequest.getEmail(),
                adminRequest.getImage(),
                adminRequest.getPassword()
        );
        adminRepository.save(admin);
        return admin;
    }

    public String saveImage(MultipartFile image) {
        if (image == null || image.isEmpty()) {
            throw new IllegalArgumentException("Image file is required");
        }

        try {
            String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
            File directory = new File(uploadDir);

            File file = new File(directory, fileName);
            image.transferTo(file);

            return fileName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save image", e);
        }
    }

    public List<AdminResponse> getAllAdmins() {
        List<Admin> students = adminRepository.findAll();
        return students.stream().map(this::mapToAdminResponse).toList();
    }

    public AdminResponse getAdminById(UUID id){
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));
        return mapToAdminResponse(admin);
    }

    private AdminResponse mapToAdminResponse(Admin admin) {
        return new AdminResponse(
                admin.getId(),
                admin.getFirstName(),
                admin.getLastName(),
                admin.getImage(),
                admin.getEmail(),
                admin.getPassword()
        );
    }

    public AdminResponse updateAdmin(UUID id, AdminRequest adminRequest) {
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with id: " + id));

        admin.setFirstName(adminRequest.getFirstName());
        admin.setLastName(adminRequest.getLastName());
        admin.setEmail(adminRequest.getEmail());
        admin.setImage(adminRequest.getImage());
        admin.setPassword(adminRequest.getPassword());
        adminRepository.save(admin);
        return mapToAdminResponse(admin);
    }

    public void deleteAdmin(UUID id) {
        Admin student = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found with ID: " + id));

        adminRepository.delete(student);
    }
    public void deleteImage(String imageFileName) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(imageFileName);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete image: " + imageFileName, e);
        }
    }

}
