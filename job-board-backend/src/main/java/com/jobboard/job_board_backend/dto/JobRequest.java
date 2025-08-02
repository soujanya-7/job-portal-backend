package com.jobboard.job_board_backend.dto;

import lombok.Data;

@Data
public class JobRequest {
    private String title;
    private String description;
    private String location;
    private String company;
    private String employmentType;
}
