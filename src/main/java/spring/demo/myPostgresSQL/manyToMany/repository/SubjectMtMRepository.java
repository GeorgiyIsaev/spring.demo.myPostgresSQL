package spring.demo.myPostgresSQL.manyToMany.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import spring.demo.myPostgresSQL.manyToMany.data.SubjectMtM;



public interface SubjectMtMRepository extends JpaRepository<SubjectMtM, Integer> {
    SubjectMtM findByUsernameId(String usernameId);
}
