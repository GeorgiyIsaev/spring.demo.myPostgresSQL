package spring.demo.myPostgresSQL.LessonData.data;

import jakarta.persistence.*;

@Entity
@Table (name = "groupStudent")
public class GroupStudent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name = "name_group")
    private String nameGroup;

    @ManyToOne
    @JoinColumn(name = "teacherID")
    private Teacher teacher;
}
