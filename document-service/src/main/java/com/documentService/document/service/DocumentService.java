package com.documentService.document.service;

import com.documentService.document.dao.DocumentRepository;
import com.documentService.document.dto.DocumentRequest;
import com.documentService.document.dto.DocumentResponse;
import com.documentService.document.entities.Document;
import com.documentService.document.exception.ValidationException;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.client.WebClient;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.UUID;

@Service
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final WebClient.Builder webClientBuilder;

    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/document-service/src/main/resources/static";
    public DocumentService(DocumentRepository documentRepository, WebClient.Builder webClientBuilder ) {
        this.documentRepository = documentRepository;
        this.webClientBuilder = webClientBuilder;

    }
    public Document addDocument(DocumentRequest documentRequest) {

        List<String> errors = new ArrayList<>();
        //check the course
        Boolean instrumentCourseExists = null;
        Boolean theoryCourseExists = null;
        if (documentRequest.getCourseType().name().equals("INSTRUMENTCOURSE")) {
            instrumentCourseExists = webClientBuilder.build().get()
                    .uri("http://course-service/api/instrumentcourse/exists/{id}", documentRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(instrumentCourseExists)) {
                errors.add("Instrument course does not exist.");
            }
        } else if (documentRequest.getCourseType().name().equals("THEORYCOURSE")) {

            theoryCourseExists = webClientBuilder.build().get()
                    .uri("http://course-service/api/theorycourse/exists/{id}", documentRequest.getCourseId())
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
            if (Boolean.FALSE.equals(theoryCourseExists)) {
                errors.add("Theory course does not exist.");
            }

        }else{
            errors.add("The course does not exist.");
        }

        // check the teacher
        Boolean teacherExists = webClientBuilder.build().get()
                .uri("http://teacher-service/api/teacher/exists/{id}", documentRequest.getTeacherId())
                .retrieve()
                .bodyToMono(Boolean.class)
                .block();

        if (Boolean.FALSE.equals(teacherExists)) {
            errors.add("Teacher does not exist.");
        }

        Document document = new Document(
                documentRequest.getFile(),
                documentRequest.getTitle(),
                documentRequest.getCourseId(),
                documentRequest.getCourseType(),
                documentRequest.getTeacherId(),
                documentRequest.getDescription(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );

        documentRepository.save(document);
        return document;
    }

    public String savePdf(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("PDF file is required");
        }

        String contentType = file.getContentType();
        if (!"application/pdf".equals(contentType)) {
            throw new IllegalArgumentException("The provided file is not a valid PDF");
        }

        try {
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            File directory = new File(uploadDir);


            // Save the file in the specified directory
            File Newfile = new File(directory, fileName);
            file.transferTo(Newfile);

            return fileName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save the PDF file", e);
        }
    }

    public List<DocumentResponse> getAllDocuments() {
        List<Document> documents = documentRepository.findAll();
        return documents.stream().map(this::mapToDocumentResponse).toList();
    }

    private DocumentResponse mapToDocumentResponse (Document document){
        return new DocumentResponse(
                document.getId(),
                document.getFile(),
                document.getTitle(),
                document.getCourseId(),
                document.getCourseType(),
                document.getTeacherId(),
                document.getDescription(),
                document.getCreatedAt(),
                document.getUpdatedAt()
        );
    }

    public void updateDocument(UUID id, DocumentRequest documentRequest) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found with id: " + id));
        document.setFile(documentRequest.getFile());
        document.setTitle(documentRequest.getTitle());
        document.setCourseId(documentRequest.getCourseId());
        document.setCourseType(documentRequest.getCourseType());
        document.setTeacherId(documentRequest.getTeacherId());
        document.setDescription(documentRequest.getDescription());
        document.setCreatedAt(LocalDateTime.now());
        document.setUpdatedAt(LocalDateTime.now());
        documentRepository.save(document);
    }

    public void deleteDocument(UUID id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found with id: " + id));
        documentRepository.delete(document);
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

    public DocumentResponse getDocumentById(UUID id) {
        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found with id: " + id));

        deleteFile(document.getFile());
        return mapToDocumentResponse(document);
    }

    public void deleteFile(String fileName) {
        try {
            Path filePath = Paths.get(uploadDir).resolve(fileName);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to delete the file: " + fileName, e);
        }
    }
}
