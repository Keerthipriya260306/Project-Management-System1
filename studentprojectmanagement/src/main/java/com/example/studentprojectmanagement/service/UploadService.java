package com.example.studentprojectmanagement.service;

import com.example.studentprojectmanagement.model.Upload;
import com.example.studentprojectmanagement.repository.UploadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UploadService {

    @Autowired
    private UploadRepository repository;

    public Upload save(Upload upload) {
        return repository.save(upload);
    }

    public List<Upload> getAll() {
        return repository.findAll();
    }

    public Upload update(Long id, Upload updatedUpload) {
        Upload upload = repository.findById(id).orElseThrow(() -> new RuntimeException("Upload not found"));
        if(updatedUpload.getStatus() != null) upload.setStatus(updatedUpload.getStatus());
        if(updatedUpload.getMentorFeedback() != null) upload.setMentorFeedback(updatedUpload.getMentorFeedback());
        if(updatedUpload.getHodApproval() != null) upload.setHodApproval(updatedUpload.getHodApproval());
        return repository.save(upload);
    }
}

