package iil.learning.hrm.auth.security;

import iil.learning.hrm.project.repo.ProjectRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service("projectSecurityService")
@RequiredArgsConstructor
public class ProjectSecurityService {
    private final ProjectRepo projectRepo;
    private final CurrentUserService currentUserService;

    public boolean isManager(Long projectId){
        Long employeeId = currentUserService.getCurrentEmpId();
        if (employeeId==null){
            return false;
        }
        return projectRepo.findById(projectId).map(project -> project.getManager()!=null && project.getManager().getId().equals(employeeId)).orElse(false);
    }
}
