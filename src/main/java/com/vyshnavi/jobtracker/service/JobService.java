package com.vyshnavi.jobtracker.service;

import com.vyshnavi.jobtracker.entity.Job;
import com.vyshnavi.jobtracker.enums.JobStatus;
import com.vyshnavi.jobtracker.exception.ResourceNotFoundException;
import com.vyshnavi.jobtracker.repository.JobRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job addJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    public Job updateJobStatus(Long id, JobStatus status) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id " + id));

        job.setStatus(status);
        return jobRepository.save(job);
    }

    public void deleteJob(Long id) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id " + id));

        jobRepository.delete(job);
    }

    public List<Job> searchByCompany(String company) {
        return jobRepository.findByCompanyContainingIgnoreCase(company);
    }

    public List<Job> filterByStatus(JobStatus status) {
        return jobRepository.findByStatus(status);
    }

    public List<Job> filterByTech(String tech) {
        return jobRepository.findByTechStackContainingIgnoreCase(tech);
    }
}
