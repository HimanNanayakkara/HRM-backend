package iil.learning.hrm.auth.security;

import iil.learning.hrm.task.repo.TaskRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service("taskSecurityService")
@RequiredArgsConstructor
public class TaskSecurityService {
    private final TaskRepo taskRepo;
    private final CurrentUserService currentUserService;

    public boolean isTaskOwner(Long taskId){
        Long employeeId=currentUserService.getCurrentEmpId();
        if (employeeId==null) return false;
        return taskRepo.findById(taskId)
                .map(task-> {
                    boolean isAssignedEmployee = task.getAssignedEmployee() != null && task.getAssignedEmployee().getId().equals(employeeId);
                    boolean isManager = task.getProject().getManager() != null && task.getProject().getManager().getId().equals(employeeId);
                    return isAssignedEmployee || isManager;
                }).orElse(false);
    }
}
