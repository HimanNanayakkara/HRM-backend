package iil.learning.hrm.job.service;

import iil.learning.hrm.entity.Job;
import iil.learning.hrm.exception.ResourceNotFoundException;
import iil.learning.hrm.job.dto.JobRequestDto;
import iil.learning.hrm.job.dto.JobResponseDto;
import iil.learning.hrm.job.mapper.JobMapper;
import iil.learning.hrm.job.repo.JobRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepo jobRepo;
    private final JobMapper jobMapper;

    public JobResponseDto createJob(JobRequestDto requestDto){
        Job job=jobMapper.toEntity(requestDto);
        return jobMapper.toDto(jobRepo.save(job));
    }

    public Page<JobResponseDto> getAllJobs(
            String title,
            Pageable pageable
    ){
        Page<Job>jobPage;
        if (title!=null && !title.isBlank()){
            jobPage=jobRepo.findByTitleContainingIgnoreCase(title, pageable);
        }else{
        jobPage=jobRepo.findAll(pageable);}
        return jobPage.map(jobMapper::toDto);
    }

    public JobResponseDto jobById(Long id){
        Job job= jobRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("job id '"+id+"' not found"));
        return jobMapper.toDto(job);
    }

    public JobResponseDto updateJob(Long id, JobRequestDto dto){
        Job job= jobRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("job id '"+id+"' not found"));
        job.setTitle(dto.getTitle());
        jobRepo.save(job);
        return jobMapper.toDto(job);

    }

    public void deleteJob (Long id){
        Job job= jobRepo.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("job id '"+id+"' not found"));
        if (!job.getEmployees().isEmpty()) {
            throw new IllegalStateException("Cannot delete a job with employees");
        }
        jobRepo.delete(job);
    }
}
