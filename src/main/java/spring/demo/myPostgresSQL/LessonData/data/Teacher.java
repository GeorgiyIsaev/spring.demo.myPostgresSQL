package spring.demo.myPostgresSQL.LessonData.data;

import jakarta.persistence.*;

@Entity
@Table(name = "teacher")
public class Teacher {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String ferst_name;
    private String last_name;
    private String department;
    private String specialty;

    public Teacher() {
    }

    public Teacher(Integer id, String ferst_name, String last_name, String department, String specialty) {
        this.id = id;
        this.ferst_name = ferst_name;
        this.last_name = last_name;
        this.department = department;
        this.specialty = specialty;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFerst_name() {
        return ferst_name;
    }

    public void setFerst_name(String ferst_name) {
        this.ferst_name = ferst_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "id=" + id +
                ", ferst_name='" + ferst_name + '\'' +
                ", last_name='" + last_name + '\'' +
                ", department='" + department + '\'' +
                ", specialty='" + specialty + '\'' +
                '}';
    }
}
