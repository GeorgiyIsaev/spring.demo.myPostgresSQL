package spring.demo.myPostgresSQL.LessonData.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.demo.myPostgresSQL.LessonData.data.Teacher;

public interface TeacherRepository extends JpaRepository<Teacher, Integer> {
}
