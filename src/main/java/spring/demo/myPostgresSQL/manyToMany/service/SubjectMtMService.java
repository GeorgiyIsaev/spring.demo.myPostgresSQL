package spring.demo.myPostgresSQL.manyToMany.service;

import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToMany.data.SubjectMtM;
import spring.demo.myPostgresSQL.manyToMany.repository.GroupMtMRepository;
import spring.demo.myPostgresSQL.manyToMany.repository.SubjectMtMRepository;

import java.util.List;

@Service
public class SubjectMtMService {
    public final SubjectMtMRepository subjectMtMRepository;

    public SubjectMtMService(SubjectMtMRepository subjectMtMRepository) {
        this.subjectMtMRepository = subjectMtMRepository;
    }

    public List<SubjectMtM> findALl() {
        return subjectMtMRepository.findAll();
    }

    public SubjectMtM findByUsernameId(String username) {
        return subjectMtMRepository.findByUsernameId(username);
    }

    public SubjectMtM save(SubjectMtM subjectMtM) {
        return subjectMtMRepository.save(subjectMtM);
    }
}
