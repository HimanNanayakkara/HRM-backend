package iil.learning.hrm.task.repo;

import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.Task;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepo extends JpaRepository<Task,Long>, JpaSpecificationExecutor<Task> {
    Page<Task> findByAssignedEmployee_Id(Long employeeId, Pageable pageable);

    List<Task> findByAssignedEmployee(Employee assignedEmployee);
}
