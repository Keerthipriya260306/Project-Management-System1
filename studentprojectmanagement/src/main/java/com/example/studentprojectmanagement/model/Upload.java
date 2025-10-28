package com.example.studentprojectmanagement.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Upload {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String studentName;   // Name
    private String registerNo;    // Register Number
    private String section;       // Section
    private String year;          // Year

    private String title;         // Project Title
    private String description;   // Project Description
    private String fileName;      // Uploaded File

    private String status = "Pending";          // Pending / Approved / Rejected
    private String mentorFeedback;              // Mentor Feedback
    private String hodApproval;                 // HOD Final Approval

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getRegisterNo() { return registerNo; }
    public void setRegisterNo(String registerNo) { this.registerNo = registerNo; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public String getYear() { return year; }
    public void setYear(String year) { this.year = year; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getFileName() { return fileName; }
    public void setFileName(String fileName) { this.fileName = fileName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getMentorFeedback() { return mentorFeedback; }
    public void setMentorFeedback(String mentorFeedback) { this.mentorFeedback = mentorFeedback; }

    public String getHodApproval() { return hodApproval; }
    public void setHodApproval(String hodApproval) { this.hodApproval = hodApproval; }
}

