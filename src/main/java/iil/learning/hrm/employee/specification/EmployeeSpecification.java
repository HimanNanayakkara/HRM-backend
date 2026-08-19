package iil.learning.hrm.employee.specification;

import iil.learning.hrm.entity.Employee;

import org.springframework.data.jpa.domain.Specification;



public class EmployeeSpecification{
    private EmployeeSpecification(){}

    public static Specification<Employee>firstNameContains(String firstName){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")),"%"+firstName.toLowerCase()+"%");
    }
    public static Specification<Employee>lastNameContains(String lastName){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")),"%"+lastName.toLowerCase()+"%");
    }

    public static Specification<Employee> emailContains(String email) {
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.like(criteriaBuilder.lower(root.get("email")), "%" + email.toLowerCase() + "%");
    }

    public static Specification<Employee> salaryGreaterThan(Integer salary) {
        return (root, query, cb) ->
                cb.greaterThanOrEqualTo(root.get("salary"), salary);
    }

    public static Specification<Employee> salaryLessThan(Integer salary) {
        return (root, query, cb) ->
                cb.lessThanOrEqualTo(root.get("salary"), salary);
    }


    public static Specification<Employee>deptIdEquals(Long deptId){
        return (root, query, criteriaBuilder) ->
                criteriaBuilder.equal(root.get("department").get("id"),deptId);
    }

    public static Specification<Employee> jobIdEquals(Long jobId) {
        return (root, query, cb) ->
                cb.equal(
                        root.get("job").get("id"),
                        jobId
                );
    }

}
