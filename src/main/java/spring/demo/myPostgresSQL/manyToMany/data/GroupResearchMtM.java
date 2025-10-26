package spring.demo.myPostgresSQL.manyToMany.data;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "group_mtm")
public class GroupResearchMtM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "group_name")
    private String name;
    @Column(name = "information")
    private String information;

    @ManyToMany(cascade = {CascadeType.MERGE, CascadeType.PERSIST})
    @JoinTable(name = "groups_subjects_mtm",
                joinColumns = {@JoinColumn(name = "group_id")},
                inverseJoinColumns = {@JoinColumn(name = "subject_id")})
    private List<SubjectMtM> subjects = new ArrayList<>();

    public GroupResearchMtM() {
      //  this.subjects = new ArrayList<>();
    }

    public GroupResearchMtM(String name, String information) {
        this.name = name;
        this.information = information;
        this.subjects = new ArrayList<>();
    }

    public GroupResearchMtM(Integer id, String name, String information, List<SubjectMtM> subjects) {
        this.id = id;
        this.name = name;
        this.information = information;
        this.subjects = subjects;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getInformation() {
        return information;
    }

    public void setInformation(String information) {
        this.information = information;
    }

    public List<SubjectMtM> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<SubjectMtM> subjects) {
        this.subjects = subjects;
    }

    public void addSubject(SubjectMtM subjectMtM){
        subjectMtM.getGroupResearchMtMS().add(this);
        getSubjects().add(subjectMtM);
    }
    @Override
    public String toString() {
        return "GroupResearchMtM{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", information='" + information + '\'' +
                //", subjects=" + subjects +
                '}';
    }
}
