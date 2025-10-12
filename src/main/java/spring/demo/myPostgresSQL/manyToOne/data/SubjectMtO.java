package spring.demo.myPostgresSQL.manyToOne.data;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;


@Entity
@Table(name = "subject_mto")
public class SubjectMtO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "username_id")
    private String usernameId;
    @Column(name = "first_name")
    private String firstName;
    @Column(name = "weight")
    private Integer weight;

 //   @OneToMany(mappedBy = "subject", cascade = CascadeType.ALL)
    @OneToMany(mappedBy = "subject")
    private List<RecordingMtO> recordings;

    public SubjectMtO() {
    }

    public SubjectMtO(String usernameId, String firstName) {
        this.usernameId = usernameId;
        this.firstName = firstName;
    }

    public SubjectMtO(Integer id, String usernameId, String firstName, Integer weight, List<RecordingMtO> recordings) {
        this.id = id;
        this.usernameId = usernameId;
        this.firstName = firstName;
        this.weight = weight;
        this.recordings = recordings;
    }

    public void addRecording(RecordingMtO recordingMtO){
        if(recordings == null){
            recordings = new ArrayList<>();
        }
        recordingMtO.setSubject(this);
        recordings.add(recordingMtO);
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

    public List<RecordingMtO> getRecordings() {
        return recordings;
    }

    public void setRecordings(List<RecordingMtO> recordings) {
        this.recordings = recordings;
    }

    @Override
    public String toString() {
        return "SubjectMtO{" +
                "id=" + id +
                ", usernameId='" + usernameId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", weight=" + weight +
              //  ", recordings=" + recordings +
                '}';
    }
}
