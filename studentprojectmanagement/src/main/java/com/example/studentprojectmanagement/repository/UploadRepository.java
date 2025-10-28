package com.example.studentprojectmanagement.repository;

import com.example.studentprojectmanagement.model.Upload;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UploadRepository extends JpaRepository<Upload, Long> {
    // You can add custom queries later if needed
}
