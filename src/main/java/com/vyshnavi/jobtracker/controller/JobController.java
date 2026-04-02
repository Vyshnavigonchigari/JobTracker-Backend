package com.vyshnavi.jobtracker.controller;

import com.vyshnavi.jobtracker.entity.Job;
import com.vyshnavi.jobtracker.enums.JobStatus;
import com.vyshnavi.jobtracker.service.JobService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/jobs")
public class JobController {
    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return jobService.addJob(job);
    }

    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    @PutMapping("/{id}")
    public Job updateJob(@PathVariable Long id, @RequestParam JobStatus status) {
        return jobService.updateJobStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public String deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return "Job deleted successfully";
    }

    @GetMapping("/search")
    public List<Job> searchByCompany(@RequestParam String company) {
        return jobService.searchByCompany(company);
    }

    @GetMapping("/filter/status")
    public List<Job> filterByStatus(@RequestParam JobStatus status) {
        return jobService.filterByStatus(status);
    }

    @GetMapping("/filter/tech")
    public List<Job> filterByTech(@RequestParam String tech) {
        return jobService.filterByTech(tech);
    }
}
