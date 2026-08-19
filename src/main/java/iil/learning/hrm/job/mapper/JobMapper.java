package iil.learning.hrm.job.mapper;

import iil.learning.hrm.entity.Job;
import iil.learning.hrm.job.dto.JobRequestDto;
import iil.learning.hrm.job.dto.JobResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {
    @Mapping(target = "id",ignore = true)
    Job toEntity (JobRequestDto dto);
    JobResponseDto toDto(Job job);
}
