package iil.learning.hrm.auth.security;

import iil.learning.hrm.entity.Employee;
import iil.learning.hrm.entity.User;
import iil.learning.hrm.enums.Role;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class CurrentUserService {
    public CustomUserDetails getCurrentUser(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        return (CustomUserDetails) authentication.getPrincipal();
    }

    public User getCurrentUserEntity(){
        return getCurrentUser().getUser();
    }

    public Long getCurrentUserId(){
        return getCurrentUser().getUserId();
    }

    public String getCurrentUsername(){
        return getCurrentUser().getUsername();
    }

    public Role getCurrentRole(){
        return getCurrentUser().getUser().getRole();
    }

    public Employee getCurrentEmployee(){
        return getCurrentUser().getUser().getEmployee();
    }

    public Long getCurrentEmpId(){
        return getCurrentUser().getEmployeeId();
    }
}
