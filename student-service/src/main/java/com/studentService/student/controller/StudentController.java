package com.studentService.student.controller;


import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;


import com.studentService.student.dto.StudentResponse;
import com.studentService.student.dto.StudentRequest;
import com.studentService.student.entites.Student;
import com.studentService.student.service.StudentService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;


import java.io.IOException;
import java.net.MalformedURLException;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;


@RestController
@RequestMapping("/api/student")
public class StudentController {

    private final StudentService studentService;
    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/student-service/src/main/resources/static";

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<String> addStudent(
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("age") int age,
            @RequestParam("gender") String gender,
            @RequestParam("address") String address,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam(value = "image", required = false) MultipartFile image) throws IOException {

        // Check if the email already exists
        if (studentService.isEmailExist(email)) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("{\"message\": \"Email already exists. Please choose another one.\"}");
        }

        String imageFileName = "default-image.png";
        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {
                imageFileName = studentService.saveImage(image);
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }

        StudentRequest studentRequest = new StudentRequest();
        studentRequest.setFirstName(firstName);
        studentRequest.setLastName(lastName);
        studentRequest.setAge(age);
        studentRequest.setGender(gender);
        studentRequest.setAddress(address);
        studentRequest.setPhone(phone);
        studentRequest.setEmail(email);
        studentRequest.setPassword(password);
        studentRequest.setImage(imageFileName);

        studentService.addStudent(studentRequest); // Save the student
        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Student created successfully.");
    }


    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<StudentResponse> getAllStudents() {
        return studentService.getAllStudents();

    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StudentResponse getStudentById(@PathVariable UUID id) {
        return studentService.getStudentById(id);
    }

    @GetMapping("/exists/")
    @ResponseStatus(HttpStatus.OK)
    public boolean doesStudentExist(@PathVariable UUID id) {
        return studentService.doesStudentExist(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StudentResponse updateStudent(
            @PathVariable UUID id,
            @RequestParam("firstName") String firstName,
            @RequestParam("lastName") String lastName,
            @RequestParam("age") int age,
            @RequestParam("gender") String gender,
            @RequestParam("address") String address,
            @RequestParam("phone") String phone,
            @RequestParam("email") String email,
            @RequestParam("password") String password,
            @RequestParam(value = "image", required = false) MultipartFile image) throws IOException {

        StudentResponse existingStudent = studentService.getStudentById(id);

        String currentImage = existingStudent.getImage();
        String newImageFileName = currentImage;

        // Handle the image upload logic
        if (image != null && !image.isEmpty()) {
            if (isValidImage(image)) {
                // Check if the image is different
                if (!currentImage.equals("default-image.png")) {
                    studentService.deleteImage(currentImage); // Delete the old image
                }
                newImageFileName = studentService.saveImage(image); // Save the new image
            } else {
                throw new IllegalArgumentException("The file is not a valid image");
            }
        }

        // Prepare the student request object with updated details
        StudentRequest studentRequest = new StudentRequest();
        studentRequest.setFirstName(firstName);
        studentRequest.setLastName(lastName);
        studentRequest.setAge(age);
        studentRequest.setGender(gender);
        studentRequest.setAddress(address);
        studentRequest.setPhone(phone);
        studentRequest.setEmail(email);
        studentRequest.setPassword(password);
        studentRequest.setImage(newImageFileName);

        // Update the student record in the service
        return studentService.updateStudent(id, studentRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable UUID id) {
        // Vérifier si l'étudiant existe
        StudentResponse student = studentService.getStudentById(id);
        if (student == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Student not found");
        }

        // Supprimer l'image associée si elle existe et n'est pas l'image par défaut
        String imageFileName = student.getImage();
        if (imageFileName != null && !"default-image.png".equals(imageFileName)) {
            try {
                studentService.deleteImage(imageFileName);
            } catch (Exception e) {
                throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error deleting image", e);
            }
        }

        // Supprimer l'étudiant
        studentService.deleteStudent(id);
    }


    public boolean isValidImage(MultipartFile image) {

        String contentType = image.getContentType();
        return contentType != null && contentType.startsWith("image/");
    }

    @GetMapping("/images/{filename}")
    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
        try {
            // Construire le chemin complet pour le fichier
            Path filePath = Paths.get(uploadDir).resolve(filename);
            UrlResource resource = new UrlResource(filePath.toUri());

            // Vérifier si le fichier existe
            if (resource.exists()) {
                // Obtenir l'extension du fichier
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
