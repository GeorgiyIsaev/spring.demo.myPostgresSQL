//package spring.demo.myPostgresSQL.researchMtO.data;
//
//import jakarta.persistence.*;
//
//
//@Entity
//@Table(name = "recording")
//public class RecordingMtO {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//    @Column(name = "info")
//    private String info;
//    @Column(name = "fixation_time")
//    private String fixationTime;
//    @ManyToOne
//    @JoinColumn(name = "test_subject_id")
//    private TestSubject testSubject;
//
//
//    public RecordingMtO() {
//    }
//
//    public RecordingMtO(Integer id, String info, String fixationTime, TestSubject testSubject) {
//        this.id = id;
//        this.info = info;
//        this.fixationTime = fixationTime;
//        this.testSubject = testSubject;
//    }
//
//    public RecordingMtO(String info, String fixationTime) {
//        this.info = info;
//        this.fixationTime = fixationTime;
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
//    public String getInfo() {
//        return info;
//    }
//
//    public void setInfo(String info) {
//        this.info = info;
//    }
//
//    public String getFixationTime() {
//        return fixationTime;
//    }
//
//    public void setFixationTime(String fixationTime) {
//        this.fixationTime = fixationTime;
//    }
//
//    public TestSubject getTestSubject() {
//        return testSubject;
//    }
//
//    public void setTestSubject(TestSubject testSubject) {
//        this.testSubject = testSubject;
//    }
//
//    @Override
//    public String toString() {
//        return "RecordingMtO{" +
//                "id=" + id +
//                ", info='" + info + '\'' +
//                ", fixationTime='" + fixationTime + '\'' +
//                ", testSubject=" + testSubject.getFirstName() +
//                '}';
//    }
//}
