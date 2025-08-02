package com.jobboard.job_board_backend.repository;

import com.jobboard.job_board_backend.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByPostedBy(String postedBy);
}
