package com.studentService.student.service;

import com.studentService.student.dao.StudentRepository;
import com.studentService.student.dto.StudentResponse;
import com.studentService.student.dto.StudentRequest;
import com.studentService.student.entites.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

import java.io.File;
import java.io.IOException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/student-service/src/main/resources/static";


    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student addStudent(StudentRequest studentRequest) {
        if (studentRepository.existsByEmail(studentRequest.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        Student student = new Student(
                studentRequest.getFirstName(),
                studentRequest.getLastName(),
                studentRequest.getAge(),
                studentRequest.getGender(),
                studentRequest.getAddress(),
                studentRequest.getPhone(),
                studentRequest.getImage(),
                studentRequest.getEmail(),
                studentRequest.getPassword()
        );

        studentRepository.save(student);
        return student;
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


    public StudentResponse getStudentById(UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        return mapToStudentResponse(student);
    }


    public boolean doesStudentExist(UUID id) {
        return studentRepository.existsById(id);
    }

    public List<StudentResponse> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(this::mapToStudentResponse).toList();
    }

    private StudentResponse mapToStudentResponse(Student student){
        return new StudentResponse(
                student.getId(),
                student.getFirstName(),
                student.getLastName(),
                student.getAge(),
                student.getGender(),
                student.getAddress(),
                student.getPhone(),
                student.getImage(),
                student.getEmail(),
                student.getPassword()
        );
    }

    public StudentResponse updateStudent(UUID id, StudentRequest studentRequest) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));

        student.setFirstName(studentRequest.getFirstName());
        student.setLastName(studentRequest.getLastName());
        student.setAge(studentRequest.getAge());
        student.setGender(studentRequest.getGender());
        student.setAddress(studentRequest.getAddress());
        student.setPhone(studentRequest.getPhone());
        student.setImage(studentRequest.getImage());
        student.setEmail(studentRequest.getEmail());
        student.setPassword(studentRequest.getPassword());
        studentRepository.save(student);
        return mapToStudentResponse(student);
    }

    public void deleteStudent(UUID id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + id));

        studentRepository.delete(student);
    }

    public void deleteImage(String imageFileName) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(imageFileName);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete image: " + imageFileName, e);
        }
    }

    public boolean isEmailExist(String email) {
        return studentRepository.existsByEmail(email); // Assuming you have a method in the repository to check for email
    }




}
