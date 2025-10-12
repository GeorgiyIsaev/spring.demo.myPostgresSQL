package spring.demo.myPostgresSQL.manyToOne.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;

import java.util.List;


public interface RecordingMtORepository extends JpaRepository<RecordingMtO, Integer> {
    List<RecordingMtO> findBySubject(SubjectMtO subject);
}

