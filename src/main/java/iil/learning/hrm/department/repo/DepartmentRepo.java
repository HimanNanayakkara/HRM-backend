package iil.learning.hrm.department.repo;

import iil.learning.hrm.entity.Department;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DepartmentRepo extends JpaRepository<Department,Long> {
    Page<Department> findByNameContainingIgnoreCase(String name, Pageable pageable);

}
