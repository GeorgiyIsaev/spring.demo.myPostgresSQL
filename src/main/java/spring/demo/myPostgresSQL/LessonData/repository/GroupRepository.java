package spring.demo.myPostgresSQL.LessonData.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.demo.myPostgresSQL.LessonData.data.GroupStudent;

public interface GroupRepository  extends JpaRepository<GroupStudent, Integer> {
}
