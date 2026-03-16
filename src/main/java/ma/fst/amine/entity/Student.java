package ma.fst.amine.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id_student;

    @Column(nullable = false, length = 100)
    private String firstName_student;

    @Column(nullable = false, length = 100)
    private String lastName_student;

    @Column(nullable = false, unique = true, length = 150)
    private String email_student;

    @Column(nullable = false, length = 100)
    private String major_student;

    @Column(nullable = false)
    private Integer age_student;

    public Student() {
    }

    public Student(Long id_student, String firstName_student, String lastName_student, String email_student, String major_student, Integer age_student) {
        this.id_student = id_student;
        this.firstName_student = firstName_student;
        this.lastName_student = lastName_student;
        this.email_student = email_student;
        this.major_student = major_student;
        this.age_student = age_student;
    }

    public Long getId() {
        return id_student;
    }

    public void setId(Long id_student) {
        this.id_student = id_student;
    }

    public String getFirstName() {
        return firstName_student;
    }

    public void setFirstName(String firstName_student) {
        this.firstName_student = firstName_student;
    }

    public String getLastName() {
        return lastName_student;
    }

    public void setLastName(String lastName_student) {
        this.lastName_student = lastName_student;
    }

    public String getEmail() {
        return email_student;
    }

    public void setEmail(String email_student) {
        this.email_student = email_student;
    }

    public String getMajor() {
        return major_student;
    }

    public void setMajor(String major_student) {
        this.major_student = major_student;
    }

    public Integer getAge() {
        return age_student;
    }

    public void setAge(Integer age_student) {
        this.age_student = age_student;
    }
}