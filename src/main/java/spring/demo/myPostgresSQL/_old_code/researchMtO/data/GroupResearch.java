//package spring.demo.myPostgresSQL.researchMtO.data;
//
//import jakarta.persistence.*;
//
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table(name = "group_research")
//public class GroupResearch {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//    @Column(name = "number")
//    private String number;
//    @Column(name = "group_name")
//    private String name;
//    @Column(name = "information")
//    private String information;
//
//    @OneToMany(mappedBy = "groupResearch", cascade = CascadeType.ALL)
//    private List<TestSubject> subjects;
//
//
//
//    public GroupResearch() {
//    }
//
//    public GroupResearch(Integer id, String number, String name, String information, List<TestSubject> subjects) {
//        this.id = id;
//        this.number = number;
//        this.name = name;
//        this.information = information;
//        this.subjects = subjects;
//    }
//
//    public GroupResearch(String number, String name, String information) {
//        this.number = number;
//        this.name = name;
//        this.information = information;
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
//    public String getName() {
//        return name;
//    }
//
//    public String getNumber() {
//        return number;
//    }
//
//    public void setNumber(String number) {
//        this.number = number;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getInformation() {
//        return information;
//    }
//
//    public void setInformation(String information) {
//        this.information = information;
//    }
//
//    public List<TestSubject> getSubjects() {
//        if(subjects == null){
//            subjects = new ArrayList<>();
//        }
//        return subjects;
//    }
//
//    public void setSubjects(List<TestSubject> subjects) {
//        this.subjects = subjects;
//    }
//
//    public TestSubject getTestSubject(String identification){
//        for (TestSubject testSubject : getSubjects()){
//            if(testSubject.getIdentification().equalsIgnoreCase(identification)){
//                return testSubject;
//            }
//        }
//        return null;
//    }
//
//    public void addTestSubject(TestSubject testSubject) {
//        this.getSubjects().add(testSubject);
//    }
//
//    public void addTestSubject(String identification, String firstName, String secondName) {
//        TestSubject testSubject = new TestSubject(identification,firstName,secondName);
//        this.addTestSubject(testSubject);
//    }
//
//    @Override
//    public String toString() {
//        return "ResearchGroup{" +
//                "id=" + id +
//                ", number='" + number + '\'' +
//                ", name='" + name + '\'' +
//                ", information='" + information + '\'' +
//            //    ", testSubjects=" + getSubjects() +
//                '}';
//    }
//}
//
