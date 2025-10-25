package spring.demo.myPostgresSQL.manyToOne.data;

import jakarta.persistence.*;

import java.util.*;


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
  //  @OneToMany(mappedBy = "subject", fetch = FetchType.EAGER)
 @OneToMany(mappedBy = "subject")
 private List<RecordingMtO> recordings = new ArrayList<>();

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
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SubjectMtO that = (SubjectMtO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }

    @Override
    public String toString() {
        return "SubjectMtO{" +
                "id=" + id +
                ", usernameId='" + usernameId + '\'' +
                ", firstName='" + firstName + '\'' +
                ", weight=" + weight +
              // ", recordings=" + recordings +
                '}';
    }

    public String info(){
       return "ID: " + getId() + " - " +
                getFirstName() + " Вес: " + getWeight() +
                "(USERNAME: " +
                getUsernameId() + ") Записей: " +
                getRecordings().size() + " шт."

                ;
    }
}
