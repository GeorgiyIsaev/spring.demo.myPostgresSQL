package spring.demo.myPostgresSQL.manyToMany.data;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "subject_mtm")
public class SubjectMtM {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "username_id")
    private String usernameId;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "weight")
    private Integer weight;

    @ManyToMany(mappedBy = "subjects", fetch = FetchType.EAGER )
    private List<GroupResearchMtM> groupResearchMtMS;

    public SubjectMtM() {
        this.groupResearchMtMS = new ArrayList<>();
    }

    public SubjectMtM(String usernameId, String firstName) {
        this.usernameId = usernameId;
        this.firstName = firstName;
        this.groupResearchMtMS = new ArrayList<>();
    }

    public SubjectMtM(Integer id, String usernameId, String firstName, Integer weight, List<GroupResearchMtM> groupResearchMtMS) {
        this.id = id;
        this.usernameId = usernameId;
        this.firstName = firstName;
        this.weight = weight;
        this.groupResearchMtMS = groupResearchMtMS;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsernameId() {
        return usernameId;
    }

    public void setUsernameId(String usernameId) {
        this.usernameId = usernameId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public List<GroupResearchMtM> getGroupResearchMtMS() {
        return groupResearchMtMS;
    }

    public void setGroupResearchMtMS(List<GroupResearchMtM> groupResearchMtMS) {
        this.groupResearchMtMS = groupResearchMtMS;
    }


    @Override
    public String toString() {
        return "SubjectMtM{" +
                "id=" + id +
                ", usernameId='" + usernameId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", weight=" + weight +
               // ", groupResearchMtMS=" + groupResearchMtMS +
                '}';
    }

}
