package spring.demo.myPostgresSQL.LessonData.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.demo.myPostgresSQL.LessonData.data.Student;
import spring.demo.myPostgresSQL.LessonData.data.Teacher;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
