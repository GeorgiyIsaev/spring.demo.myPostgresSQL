package spring.demo.myPostgresSQL.manyToOne.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;

public interface SubjectMtORepository extends JpaRepository<SubjectMtO, Integer> {
    SubjectMtO findByUsernameId(String usernameId);
}
