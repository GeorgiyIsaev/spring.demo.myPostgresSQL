package spring.demo.myPostgresSQL.LessonData.data;

import jakarta.persistence.*;

@Entity
@Table (name = "student")
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @JoinColumn(name = "ferst_name")
    private String firstName;

    private String last_name;
    private String email;
    private String username;

    @ManyToOne
    @JoinColumn(name = "groupID")
    private GroupStudent groupStudent;

}
