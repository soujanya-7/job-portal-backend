package com.jobboard.job_board_backend.service;

import com.jobboard.job_board_backend.dto.JobRequest;
import com.jobboard.job_board_backend.entity.Job;
import com.jobboard.job_board_backend.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;

    public Job postJob(JobRequest request, String postedBy) {
        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .company(request.getCompany())
                .employmentType(request.getEmploymentType())
                .postedBy(postedBy)
                .build();

        return jobRepository.save(job);
    }

    public void deleteJobById(Long id, String postedBy) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        if (!job.getPostedBy().equals(postedBy)) {
            throw new RuntimeException("Unauthorized");
        }
        jobRepository.delete(job);
    }

    public Job updateJob(Long id, JobRequest request, String postedBy) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        if (!job.getPostedBy().equals(postedBy)) {
            throw new RuntimeException("Unauthorized");
        }

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setCompany(request.getCompany());
        job.setEmploymentType(request.getEmploymentType());

        return jobRepository.save(job);
    }
    public void applyToJob(Long jobId, String email) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));

        System.out.println(email + " applied to job: " + job.getTitle());
    }


    public List<Job> getJobsByPostedBy(String email) {
        return jobRepository.findByPostedBy(email);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}
