package com.teacherService.teacher.service;

import com.teacherService.teacher.dao.SpecialityRepository;
import com.teacherService.teacher.dao.TeacherRepository;
import com.teacherService.teacher.dto.TeacherRequest;
import com.teacherService.teacher.dto.TeacherResponse;
import com.teacherService.teacher.entities.Teacher;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/teacher-service/src/main/resources/static";

    public TeacherService(TeacherRepository teacherRepository) {
        this.teacherRepository = teacherRepository;
    }

    public Teacher addTeacher(TeacherRequest teacherRequest) {
        if (teacherRepository.existsByEmail(teacherRequest.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        Teacher teacher = new Teacher(
                teacherRequest.getFirstName(),
                teacherRequest.getLastName(),
                teacherRequest.getGender(),
                teacherRequest.getAddress(),
                teacherRequest.getPhone(),
                teacherRequest.getImage(),
                teacherRequest.getEmail(),
                teacherRequest.getPassword(),
                teacherRequest.getHireDate(),
                teacherRequest.getAvailable()

        );
        teacherRepository.save(teacher);
        return teacher;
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


    public TeacherResponse getTeacherById(UUID id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));

        return mapToTeacherResponse(teacher);
    }

    public List<TeacherResponse> getAllTeachers() {
        List<Teacher> teachers = teacherRepository.findAll();
        return teachers.stream().map(this::mapToTeacherResponse).toList();
    }
    private TeacherResponse mapToTeacherResponse(Teacher teacher) {
        return new TeacherResponse(
                teacher.getId(),
                teacher.getFirstName(),
                teacher.getLastName(),
                teacher.getGender(),
                teacher.getAddress(),
                teacher.getPhone(),
                teacher.getImage(),
                teacher.getEmail(),
                teacher.getPassword(),
                teacher.getHireDate(),
                teacher.getAvailable()

        );
    }

    public boolean doesTeacherExist(UUID id) {
        return teacherRepository.existsById(id);
    }

    public TeacherResponse updateTeacher(UUID id, TeacherRequest teacherRequest) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with ID: " + id));

        teacher.setFirstName(teacherRequest.getFirstName());
        teacher.setLastName(teacherRequest.getLastName());
        teacher.setGender(teacherRequest.getGender());
        teacher.setAddress(teacherRequest.getAddress());
        teacher.setPhone(teacherRequest.getPhone());
        teacher.setImage(teacherRequest.getImage());
        teacher.setEmail(teacherRequest.getEmail());
        teacher.setPassword(teacherRequest.getPassword());
        teacher.setHireDate(teacherRequest.getHireDate());
        teacher.setAvailable(teacherRequest.getAvailable());
        teacherRepository.save(teacher);
        return mapToTeacherResponse(teacher);
    }

    public void deleteTeacher(UUID id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with ID: " + id));

        teacherRepository.delete(teacher);
    }

    public void deleteImage(String imageFileName) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(imageFileName);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete image: " + imageFileName, e);
        }
    }

    public String calculateImageHash(MultipartFile image) throws IOException, NoSuchAlgorithmException {
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(image.getBytes());
        return Base64.getEncoder().encodeToString(hash);
    }

    public String calculateImageHash(String imagePath) throws IOException, NoSuchAlgorithmException {

        Path path = Paths.get(uploadDir, imagePath);
        if (!Files.exists(path)) {
            return "";
        }
        byte[] bytes = Files.readAllBytes(path);
        MessageDigest digest = MessageDigest.getInstance("SHA-256");
        byte[] hash = digest.digest(bytes);
        return Base64.getEncoder().encodeToString(hash);
    }

    public boolean doesTeacherAvailable(UUID id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Teacher not found with id: " + id));
        return teacher.getAvailable();
    }

}
