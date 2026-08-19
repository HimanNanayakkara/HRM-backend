package iil.learning.hrm.job.controller;

import iil.learning.hrm.job.dto.JobRequestDto;
import iil.learning.hrm.job.dto.JobResponseDto;
import iil.learning.hrm.job.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/jobs")
@RequiredArgsConstructor
public class JobController {
    private final JobService service;

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public JobResponseDto createJob(@RequestBody JobRequestDto dto){
        return service.createJob(dto);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public JobResponseDto JobById(@PathVariable Long id){
        return service.jobById(id);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public Page<JobResponseDto> getAllJobs(@RequestParam String title,@PageableDefault(size = 5) Pageable pageable){
        return service.getAllJobs(title,pageable);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public JobResponseDto updateJob(@PathVariable Long id, @RequestBody JobRequestDto dto ){
        return service.updateJob(id, dto);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    public String deleteJob(@PathVariable Long id) {
        service.deleteJob(id);
        return "Job successfully deleted";
    }

}
