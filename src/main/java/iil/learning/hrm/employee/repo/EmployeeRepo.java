package iil.learning.hrm.employee.repo;

import iil.learning.hrm.entity.Department;
import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepo extends JpaRepository<Employee,Long>, JpaSpecificationExecutor<Employee> {

}
