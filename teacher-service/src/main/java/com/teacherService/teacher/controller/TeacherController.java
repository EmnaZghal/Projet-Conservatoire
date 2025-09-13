package com.teacherService.teacher.controller;

import com.teacherService.teacher.entities.Specialty;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;

import com.teacherService.teacher.dto.TeacherRequest;
import com.teacherService.teacher.dto.TeacherResponse;
import com.teacherService.teacher.entities.Teacher;
import com.teacherService.teacher.service.TeacherService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.net.MalformedURLException;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.nio.file.Path;
import java.nio.file.Paths;



@RestController
@RequestMapping("/api/teacher")
public class TeacherController {

    private final TeacherService teacherService;
    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/teacher-service/src/main/resources/static";


    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public Teacher addTeacher(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("gender") String gender,
            @RequestParam("address") String address,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("available") Boolean available,
            @RequestParam("hireDate") @DateTimeFormat(pattern = "yyyy-MM-dd") Date hireDate,
            @RequestParam(value = "image",  required = false) MultipartFile image
           ) throws IOException {


        String imageFileName = "default-image.png";

        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {
                imageFileName = teacherService.saveImage(image);
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }
        TeacherRequest teacherRequest = new TeacherRequest();
        teacherRequest.setFirstName(firstName);
        teacherRequest.setLastName(lastName);
        teacherRequest.setGender(gender);
        teacherRequest.setAddress(address);
        teacherRequest.setPhone(phone);
        teacherRequest.setEmail(email);
        teacherRequest.setPassword(password);
        teacherRequest.setHireDate(hireDate);
        teacherRequest.setImage(imageFileName);
        teacherRequest.setAvailable(available);
        return teacherService.addTeacher(teacherRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TeacherResponse> getAllTeachers(){
        return teacherService.getAllTeachers();

    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TeacherResponse getTeacherById(@PathVariable UUID id) {
        return teacherService.getTeacherById(id);
    }

    @GetMapping("/exists/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesTeacherExist(@PathVariable UUID id) {
        return teacherService.doesTeacherExist(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public TeacherResponse updateTeacher(
            @PathVariable UUID id,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("gender") String gender,
            @RequestParam("address") String address,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam("hireDate") @DateTimeFormat(pattern = "yyyy-MM-dd") Date hireDate,
            @RequestParam("available") Boolean available,
            @RequestParam(value = "image", required = false) MultipartFile image) throws IOException, NoSuchAlgorithmException {
        TeacherResponse existingTeacher = teacherService.getTeacherById(id);

        String currentImage = existingTeacher.getImage();
        String newImageFileName = currentImage;


        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {

                String uploadedImageHash = teacherService.calculateImageHash(image);
                String currentImageHash = teacherService.calculateImageHash(currentImage);

                if (!uploadedImageHash.equals(currentImageHash)) {

                    if (!"default-image.png".equals(currentImage)) {
                        teacherService.deleteImage(currentImage);
                    }


                    newImageFileName = teacherService.saveImage(image);
                }
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }

        TeacherRequest teacherRequest = new TeacherRequest();
        teacherRequest.setFirstName(firstName);
        teacherRequest.setLastName(lastName);
        teacherRequest.setGender(gender);
        teacherRequest.setAddress(address);
        teacherRequest.setPhone(phone);
        teacherRequest.setEmail(email);
        teacherRequest.setPassword(password);
        teacherRequest.setHireDate(hireDate);
        teacherRequest.setImage(newImageFileName);
        teacherRequest.setAvailable(available);

        return teacherService.updateTeacher(id, teacherRequest);
    }


    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTeacher(@PathVariable UUID id) {
        TeacherResponse teacher = teacherService.getTeacherById(id);

        String imageFileName = teacher.getImage();

        if (imageFileName != null && !"default-image.png".equals(imageFileName)) {
            teacherService.deleteImage(imageFileName);
        }

        teacherService.deleteTeacher(id);
    }

    @GetMapping("/available/{id}")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesTeacherAvailable(@PathVariable UUID id) {
        return teacherService.doesTeacherAvailable(id);
    }

    public boolean isValidImage(MultipartFile image) {

        String contentType = image.getContentType();
        return contentType != null && contentType.startsWith("image/");
    }

    @GetMapping("/images/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {

            Path filePath = Paths.get(uploadDir).resolve(filename);
            UrlResource resource = new UrlResource(filePath.toUri());

            // Vérifier si le fichier existe
            if (resource.exists()) {

                String extension = getFileExtension(filename);
                MediaType mediaType = getMediaType(extension);

                return ResponseEntity.ok()
                        .contentType(mediaType)
                        .body(resource);  // Pas de casting nécessaire ici
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (MalformedURLException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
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
