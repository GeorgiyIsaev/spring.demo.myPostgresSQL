package spring.demo.myPostgresSQL.manyToMany.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;

public interface GroupMtMRepository  extends JpaRepository<GroupResearchMtM, Integer> {
    GroupResearchMtM findByName(String name);
}
