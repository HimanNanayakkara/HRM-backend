package iil.learning.hrm.user.repo;

import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
@Repository
public interface UserRepo extends JpaRepository<User,Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    boolean existsByEmployeeId(Long empId);

    Optional<User> findByEmployee(Employee employee);
}
