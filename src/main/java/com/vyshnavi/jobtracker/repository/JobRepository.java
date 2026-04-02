package com.vyshnavi.jobtracker.repository;

import com.vyshnavi.jobtracker.entity.Job;
import com.vyshnavi.jobtracker.enums.JobStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository <Job,Long>{
    List<Job> findByCompanyContainingIgnoreCase(String company);

    List<Job> findByStatus(JobStatus status);

    List<Job> findByTechStackContainingIgnoreCase(String tech);

    List<Job> findByRoleContainingIgnoreCase(String role);
}
