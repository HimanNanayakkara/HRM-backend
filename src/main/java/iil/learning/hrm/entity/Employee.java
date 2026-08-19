package iil.learning.hrm.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private Integer salary;
    private LocalDate hireDate;
    private LocalDate dateOfBirth;
    @ManyToOne
    @JoinColumn(name ="deptId")
    private Department department;
    @ManyToOne
    @JoinColumn(name= "jobId")
    private Job job;
    @ManyToMany(mappedBy = "teamMembers")
    private Set<Project> projects=new HashSet<>();




}
