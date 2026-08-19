package iil.learning.hrm.job.repo;

import iil.learning.hrm.entity.Job;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepo extends JpaRepository<Job,Long> {

    Page<Job> findByTitleContainingIgnoreCase(String title, Pageable pageable);
}
