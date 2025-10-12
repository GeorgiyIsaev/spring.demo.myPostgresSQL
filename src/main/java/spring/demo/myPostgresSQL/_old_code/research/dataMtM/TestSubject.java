//package spring.demo.myPostgresSQL.research.dataMtM;
//
//import jakarta.persistence.*;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "test_subject")
//public class TestSubject {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//    @Column(name = "identification")
//    private String identification;
//    @Column(name = "first_name")
//    private String firstName;
//    @Column(name = "second_name")
//    private String secondName;
//    @Column(name = "age")
//    private Integer age;
//    @Column(name = "weight")
//    private Integer weight;
//
//    @OneToMany(mappedBy = "testSubject", cascade = CascadeType.ALL)
//    private List<RecordingMtO> recordings =new ArrayList<>();
//
//
//    @ManyToMany(mappedBy = "subjects", fetch = FetchType.EAGER )
//    private List<ResearchGroup> researchGroups;
//
//
//    public TestSubject() {
//    }
//
//    public TestSubject(Integer id, String identification, String firstName, String secondName, Integer age, Integer weight, List<RecordingMtO> recordings, List<ResearchGroup> researchGroups) {
//        this.id = id;
//        this.identification = identification;
//        this.firstName = firstName;
//        this.secondName = secondName;
//        this.age = age;
//        this.weight = weight;
//        this.recordings = recordings;
//        this.researchGroups = researchGroups;
//    }
//
//    public TestSubject(String identification, String secondName, String firstName) {
//        this.identification = identification;
//        this.firstName = firstName;
//        this.secondName = secondName;
//    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public String getIdentification() {
//        return identification;
//    }
//
//    public void setIdentification(String identification) {
//        this.identification = identification;
//    }
//
//    public String getFirstName() {
//        return firstName;
//    }
//
//    public void setFirstName(String firstName) {
//        this.firstName = firstName;
//    }
//
//    public String getSecondName() {
//        return secondName;
//    }
//
//    public void setSecondName(String secondName) {
//        this.secondName = secondName;
//    }
//
//    public Integer getAge() {
//        return age;
//    }
//
//    public void setAge(Integer age) {
//        this.age = age;
//    }
//
//    public Integer getWeight() {
//        return weight;
//    }
//
//    public void setWeight(Integer weight) {
//        this.weight = weight;
//    }
//
//    public List<RecordingMtO> getRecordings() {
//        if(recordings == null){
//            recordings = new ArrayList<>();
//        }
//        return recordings;
//    }
//
//    public void setRecordings(List<RecordingMtO> recordings) {
//        this.recordings = recordings;
//    }
//
//    public List<ResearchGroup> getResearchGroups() {
//        if(researchGroups == null){
//            researchGroups = new ArrayList<>();
//        }
//        return researchGroups;
//    }
//
//    public void setResearchGroups(List<ResearchGroup> researchGroups) {
//        this.researchGroups = researchGroups;
//    }
//
//    public void addRecording (RecordingMtO recording) {
//        this.getRecordings().add(recording);
//    }
//
//    @Override
//    public String toString() {
//        return "TestSubject{" +
//                "id=" + id +
//                ", identification='" + identification + '\'' +
//                ", firstName='" + firstName + '\'' +
//                ", secondName='" + secondName + '\'' +
//                ", age=" + age +
//                ", weight=" + weight +
//                ", recordings=" + getRecordings() +
//                //", researchGroups=" + getResearchGroups() +
//                '}';
//    }
//}
