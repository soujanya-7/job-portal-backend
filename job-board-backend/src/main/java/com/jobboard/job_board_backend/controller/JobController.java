package com.jobboard.job_board_backend.controller;

import com.jobboard.job_board_backend.dto.JobRequest;
import com.jobboard.job_board_backend.entity.Job;
import com.jobboard.job_board_backend.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @PostMapping
    public ResponseEntity<Job> postJob(@RequestBody JobRequest request, Authentication authentication) {
        String postedBy = authentication.getName();
        return ResponseEntity.ok(jobService.postJob(request, postedBy));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Job>> getMyJobs(Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(jobService.getJobsByPostedBy(email));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteJob(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        jobService.deleteJobById(id, email);
        return ResponseEntity.ok().build();
    }
    @PostMapping("/{id}/apply")
    public ResponseEntity<String> applyToJob(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        jobService.applyToJob(id, email);
        return ResponseEntity.ok("Applied successfully");
    }



    @PutMapping("/{id}")
    public ResponseEntity<Job> updateJob(@PathVariable Long id, @RequestBody JobRequest request, Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(jobService.updateJob(id, request, email));
    }


    @GetMapping
    public ResponseEntity<List<Job>> getAllJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }
}
