package com.secretaryService.secretary.controller;


import com.secretaryService.secretary.dto.SecretaryRequest;
import com.secretaryService.secretary.dto.SecretaryResponse;
import com.secretaryService.secretary.entities.Secretary;
import com.secretaryService.secretary.service.SecretaryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/secretary")
public class SecretaryController {

    private final SecretaryService secretaryService;
    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/secretary-service/src/main/resources/static";

    public SecretaryController(SecretaryService secretaryService) {
        this.secretaryService = secretaryService;
    }

    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public Secretary addSecretary(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam(value = "image",  required = false) MultipartFile image) throws IOException {
        String imageFileName = "default-image.png";

        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {
                imageFileName = secretaryService.saveImage(image);
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }
        SecretaryRequest secretaryRequest = new SecretaryRequest();
        secretaryRequest.setFirstName(firstName);
        secretaryRequest.setLastName(lastName);
        secretaryRequest.setPhone(phone);
        secretaryRequest.setEmail(email);
        secretaryRequest.setPassword(password);
        secretaryRequest.setImage(imageFileName);
        return secretaryService.addSecretary(secretaryRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<SecretaryResponse> getAllSecretaries() {
        return secretaryService.getAllSecretaries();

    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public SecretaryResponse updateSecretary(
            @PathVariable UUID id,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam(value = "image", required = false) MultipartFile image) throws IOException {

        SecretaryResponse existingSecretary = secretaryService.getSecretaryById(id);

        String currentImage = existingSecretary.getImage();
        String newImageFileName = currentImage;

        // Handle the image upload logic
        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {
                // Check if the image is different
                if (!currentImage.equals("default-image.png")) {
                    secretaryService.deleteImage(currentImage); // Delete the old image
                }
                newImageFileName = secretaryService.saveImage(image); // Save the new image
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }

        SecretaryRequest secretaryRequest = new SecretaryRequest();
        secretaryRequest.setFirstName(firstName);
        secretaryRequest.setLastName(lastName);
        secretaryRequest.setPhone(phone);
        secretaryRequest.setEmail(email);
        secretaryRequest.setPassword(password);
        secretaryRequest.setImage(newImageFileName);
        return  secretaryService.updateSecretary(id, secretaryRequest);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteSecretary(@PathVariable UUID id) {
        SecretaryResponse secretary = secretaryService.getSecretaryById(id);
        String imageFileName = secretary.getImage();
        if(imageFileName != null && !"default-image.png".equals(imageFileName)) {
            secretaryService.deleteImage(imageFileName);
        }
        secretaryService.deleteSecretary(id);
    }
    public boolean isValidImage(MultipartFile image) {

        String contentType = image.getContentType();
        return contentType != null && contentType.startsWith("image/");
    }
    // Méthode pour obtenir l'extension du fichier
    private String getFileExtension(String filename) {
        int dotIndex = filename.lastIndexOf('.');
        if (dotIndex > 0) {
            return filename.substring(dotIndex + 1).toLowerCase();
        }
        return "";
    }

    // Méthode pour obtenir le type MIME basé sur l'extension
    private MediaType getMediaType(String extension) {
        switch (extension) {
            case "jpg":
            case "jpeg":
                return MediaType.IMAGE_JPEG;
            case "png":
                return MediaType.IMAGE_PNG;
            case "gif":
                return MediaType.IMAGE_GIF;
            case "bmp":
                return MediaType.valueOf("image/bmp");
            case "webp":
                return MediaType.valueOf("image/webp");
            default:
                return MediaType.APPLICATION_OCTET_STREAM;
        }
    }



}
