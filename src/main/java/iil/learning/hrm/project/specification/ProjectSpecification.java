package iil.learning.hrm.project.specification;

import iil.learning.hrm.entity.Project;
import iil.learning.hrm.enums.ProjectStatus;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

public class ProjectSpecification {
    private ProjectSpecification(){};
    public static Specification<Project> nameContains(String name){
        return ((root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("name")),"%"+name.toLowerCase()+"%"));
    }
    public static Specification<Project> managerIdEquals(Long managerId){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("manager").get("id"),managerId);
    }

    public static Specification<Project> projectStatusEquals(ProjectStatus status){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("projectStatus"), status);
    }
    public static Specification<Project>startDateBefore(LocalDate startDate){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("startDate"),startDate);
    }

    public static  Specification<Project>startDateAfter(LocalDate startDate){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("startDate"),startDate);
    }

    public static Specification<Project>endDateBefore(LocalDate endDate){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("endDate"),endDate);
    }

    public static Specification<Project>endDateAfter(LocalDate endDate){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("endDate"),endDate);
    }
}
