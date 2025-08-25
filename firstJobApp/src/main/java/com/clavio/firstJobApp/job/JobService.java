package com.clavio.firstJobApp.job;

import java.util.List;

public interface JobService {
    List<Job> findAll();
    void createJob(Job job);

    Job getJobByID(Long id);

    boolean deleteJobByid(Long id);

    boolean updateJob(Long id, Job updatedJob);
}
