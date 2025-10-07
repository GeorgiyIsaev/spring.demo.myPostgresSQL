package spring.demo.myPostgresSQL.LessonData;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import spring.demo.myPostgresSQL.LessonData.data.Teacher;
import spring.demo.myPostgresSQL.LessonData.repository.GroupRepository;
import spring.demo.myPostgresSQL.LessonData.repository.StudentRepository;
import spring.demo.myPostgresSQL.LessonData.repository.TeacherRepository;

import java.util.List;

@Component
public class Test {

    private GroupRepository groupRepository;
    private StudentRepository studentRepository;
    private TeacherRepository teacherRepository;

    public Test(GroupRepository groupRepository, StudentRepository studentRepository, TeacherRepository teacherRepository) {
        this.groupRepository = groupRepository;
        this.studentRepository = studentRepository;
        this.teacherRepository = teacherRepository;
    }

    @PostConstruct
    public void init(){
        List<Teacher> teachers = teacherRepository.findAll();
        System.out.println(teachers);
    }
}
