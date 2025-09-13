package com.documentService.document.controller;

import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import com.documentService.document.dto.DocumentRequest;
import com.documentService.document.dto.DocumentResponse;
import com.documentService.document.entities.Document;
import com.documentService.document.enums.CourseType;
import com.documentService.document.service.DocumentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/document")
public class DocumentController {

    private final String uploadDir = "D:/faculté/D-IINFO/projects/SpringBoot-Project/sprinboot-microservice/microservices/document-service/src/main/resources/static";

    private final DocumentService documentService;
    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }
    @PostMapping(consumes = "multipart/form-data")
    @ResponseStatus(HttpStatus.CREATED)
    public Document addDocument(
            @RequestParam("title") String title,
            @RequestParam("courseId") UUID courseId,
            @RequestParam("courseType") CourseType courseType,
            @RequestParam("teacherId") UUID teacherId,
            @RequestParam("description") String description,
            @RequestParam(value ="file", required = false) MultipartFile file) throws IOException {

        String pdfFileName ="";
        if (file != null && !file.isEmpty()) {
            if (isValidPdf(file)) {
                pdfFileName = documentService.savePdf(file);
            } else {
                throw new IllegalArgumentException("The file is not a valid PDF");
            }
        }
        DocumentRequest documentRequest = new DocumentRequest();
        documentRequest.setTitle(title);
        documentRequest.setFile(pdfFileName);
        documentRequest.setCourseId(courseId);
        documentRequest.setCourseType(courseType);
        documentRequest.setTeacherId(teacherId);
        documentRequest.setDescription(description);

        return documentService.addDocument(documentRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<DocumentResponse> getAllDocuments(){
        return  documentService.getAllDocuments();
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateDocument(
            @PathVariable UUID id,
            @RequestParam("title") String title,
            @RequestParam("courseId") UUID courseId,
            @RequestParam("courseType") CourseType courseType,
            @RequestParam("teacherId") UUID teacherId,
            @RequestParam("description") String description,
            @RequestParam(value ="file", required = false) MultipartFile file) throws IOException {

        DocumentResponse existingDocument = documentService.getDocumentById(id);


        String pdfFileName ="";
        if (file != null && !file.isEmpty()) {
            if (isValidPdf(file)) {
                pdfFileName = documentService.savePdf(file);
            } else {
                throw new IllegalArgumentException("The file is not a valid PDF");
            }
        }
        DocumentRequest documentRequest = new DocumentRequest();
        documentRequest.setTitle(title);
        documentRequest.setFile(pdfFileName);
        documentRequest.setCourseId(courseId);
        documentRequest.setCourseType(courseType);
        documentRequest.setTeacherId(teacherId);
        documentRequest.setDescription(description);

        documentService.updateDocument(id, documentRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDocument(@PathVariable UUID id){
        documentService.deleteDocument(id);
    }


    public boolean isValidPdf(MultipartFile file) {
        String contentType = file.getContentType();
        return "application/pdf".equals(contentType);
    }

}
