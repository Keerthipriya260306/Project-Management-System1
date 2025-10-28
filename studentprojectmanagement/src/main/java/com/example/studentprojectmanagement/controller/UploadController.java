package com.example.studentprojectmanagement.controller;

import com.example.studentprojectmanagement.model.Upload;
import com.example.studentprojectmanagement.service.UploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/uploads")
public class UploadController {

    @Autowired
    private UploadService service;

    private final String uploadDir = "uploads/";

    @PostMapping
    public Upload upload(@RequestParam("studentName") String studentName,
                         @RequestParam("registerNo") String registerNo,
                         @RequestParam("section") String section,
                         @RequestParam("year") String year,
                         @RequestParam("title") String title,
                         @RequestParam("description") String description,
                         @RequestParam("file") MultipartFile file) throws Exception {

        Files.createDirectories(Paths.get(uploadDir));
        Path path = Paths.get(uploadDir + file.getOriginalFilename());
        Files.write(path, file.getBytes());

        Upload upload = new Upload();
        upload.setStudentName(studentName);
        upload.setRegisterNo(registerNo);
        upload.setSection(section);
        upload.setYear(year);
        upload.setTitle(title);
        upload.setDescription(description);
        upload.setFileName(file.getOriginalFilename());
        upload.setStatus("Pending");
        return service.save(upload);
    }

    @GetMapping
    public List<Upload> getAll() {
        return service.getAll();
    }

    @PutMapping("/{id}")
    public Upload update(@PathVariable Long id, @RequestBody Upload updatedUpload) {
        return service.update(id, updatedUpload);
    }
}