package spring.demo.myPostgresSQL.manyToOne.service;

import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;
import spring.demo.myPostgresSQL.manyToOne.repository.SubjectMtORepository;

import java.util.List;

@Service
public class SubjectService {
   private final SubjectMtORepository subjectMtORepository;

    public SubjectService(SubjectMtORepository subjectMtORepository) {
        this.subjectMtORepository = subjectMtORepository;
    }

    public List<SubjectMtO> findAll(){
        return subjectMtORepository.findAll();
    }

    public SubjectMtO findByUserName(String username){
        return subjectMtORepository.findByUsernameId(username);
    }

    public SubjectMtO save(SubjectMtO subject){
        return subjectMtORepository.save(subject);
    }

    public SubjectMtO findById(int id){
        return subjectMtORepository.findById(id).get();
    }
}
