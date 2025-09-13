package com.secretaryService.secretary.service;


import com.secretaryService.secretary.dao.SecretaryRepository;
import com.secretaryService.secretary.dto.SecretaryRequest;
import com.secretaryService.secretary.dto.SecretaryResponse;
import com.secretaryService.secretary.entities.Secretary;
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
public class SecretaryService {

    private final SecretaryRepository secretaryRepository;

    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/secretary-service/src/main/resources/static";

    public SecretaryService(SecretaryRepository secretaryRepository) {
        this.secretaryRepository = secretaryRepository;
    }

    public Secretary addSecretary(SecretaryRequest secretaryRequest) {
        if (secretaryRepository.existsByEmail(secretaryRequest.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Secretary secretary = new Secretary(
                secretaryRequest.getFirstName(),
                secretaryRequest.getLastName(),
                secretaryRequest.getPhone(),
                secretaryRequest.getImage(),
                secretaryRequest.getEmail(),
                secretaryRequest.getPassword()
        );
        secretaryRepository.save(secretary);
        return secretary;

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

    public List<SecretaryResponse> getAllSecretaries() {
        List<Secretary> secretaries = secretaryRepository.findAll();
        return secretaries.stream().map(this::mapToSecretaryResponse).toList();
    }
    public SecretaryResponse mapToSecretaryResponse(Secretary secretary) {
        return new SecretaryResponse(
                secretary.getId(),
                secretary.getFirstName(),
                secretary.getLastName(),
                secretary.getPhone(),
                secretary.getImage(),
                secretary.getEmail(),
                secretary.getPassword()
        );
    }

    public SecretaryResponse updateSecretary(UUID id, SecretaryRequest secretaryRequest) {
        Secretary secretary = secretaryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Secretary not found"));

        secretary.setFirstName(secretaryRequest.getFirstName());
        secretary.setLastName(secretaryRequest.getLastName());
        secretary.setPhone(secretaryRequest.getPhone());
        secretary.setImage(secretaryRequest.getImage());
        secretary.setEmail(secretaryRequest.getEmail());
        secretary.setPassword(secretaryRequest.getPassword());
        secretaryRepository.save(secretary);
        return mapToSecretaryResponse(secretary);
    }

    public void deleteSecretary(UUID id) {
        Secretary secretary = secretaryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Secretary not found"));
        secretaryRepository.delete(secretary);
    }

    public void deleteImage(String imageFileName) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(imageFileName);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete image: " + imageFileName, e);
        }
    }

    public SecretaryResponse getSecretaryById(UUID id){
        Secretary secretary = secretaryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Secretary not found with id: " + id));
    return mapToSecretaryResponse(secretary);
    }
}
