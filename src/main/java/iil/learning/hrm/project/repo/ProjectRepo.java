package iil.learning.hrm.project.repo;

import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProjectRepo extends JpaRepository <Project,Long>, JpaSpecificationExecutor<Project> {

    List<Project> findByManager(Employee manager);
}
