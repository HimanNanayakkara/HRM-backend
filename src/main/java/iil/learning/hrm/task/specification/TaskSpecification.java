package iil.learning.hrm.task.specification;

import iil.learning.hrm.entity.Project;
import iil.learning.hrm.entity.Task;
import iil.learning.hrm.enums.ProjectStatus;
import iil.learning.hrm.enums.TaskStatus;
import iil.learning.hrm.task.repo.TaskRepo;
import lombok.NoArgsConstructor;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;

@NoArgsConstructor
public class TaskSpecification {
    public static Specification<Task> nameContains(String name) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), "%" + name + "%");
    }

    public static Specification<Task> taskStatusEquals(TaskStatus status) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("taskStatus"), status);
    }

    public static Specification<Task> createdAtBefore(LocalDate createdAt) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), createdAt);
    }

    public static Specification<Task> createdAtAfter(LocalDate createdAt) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), createdAt);
    }

    public static Specification<Task> dueDateBefore(LocalDate dueDate) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.lessThanOrEqualTo(root.get("dueDate"), dueDate);
    }

    public static Specification<Task> dueDateAfter(LocalDate dueDate) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.greaterThanOrEqualTo(root.get("dueDate"), dueDate);
    }

    public static Specification<Task> projectIdEquals(Long id){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("project").get("id"),id);
    }

    public static Specification<Task> assignedEmployeeIdEquals(Long id){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("assignedEmployee").get("id"),id);
    }

}