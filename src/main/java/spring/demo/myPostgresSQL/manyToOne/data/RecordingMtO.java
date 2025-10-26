package spring.demo.myPostgresSQL.manyToOne.data;

import jakarta.persistence.*;

import java.util.Objects;

@Entity
@Table(name = "recording_mto")
public class RecordingMtO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "info")
    private String info;
    @Column(name = "fixation_time")
    private String fixationTime;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private SubjectMtO subject;

    public RecordingMtO() {
    }

    public RecordingMtO(String info, String fixationTime) {
        this.info = info;
        this.fixationTime = fixationTime;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getInfo() {
        return info;
    }

    public void setInfo(String info) {
        this.info = info;
    }

    public String getFixationTime() {
        return fixationTime;
    }

    public void setFixationTime(String fixationTime) {
        this.fixationTime = fixationTime;
    }

    public SubjectMtO getSubject() {
        return subject;
    }

    public void setSubject(SubjectMtO subject) {
        this.subject = subject;
    }

    public boolean isSubject(){
        return subject != null;
    }

    public RecordingMtO(Integer id, String info, String fixationTime, SubjectMtO subject) {
        this.id = id;
        this.info = info;
        this.fixationTime = fixationTime;
        this.subject = subject;
    }

    @Override
    public String toString() {
        return "RecordingMtO{" +
                "id=" + id +
                ", info='" + info + '\'' +
                ", fixationTime='" + fixationTime + '\'' +
                //", subject=" + subject +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RecordingMtO that = (RecordingMtO) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(id);
    }
}
