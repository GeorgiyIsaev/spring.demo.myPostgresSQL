package spring.demo.myPostgresSQL.manyToOne.service;

import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;
import spring.demo.myPostgresSQL.manyToOne.repository.RecordingMtORepository;

import java.util.List;

@Service
public class RecordingService {
    private final RecordingMtORepository repository;

    public RecordingService(RecordingMtORepository repository) {
        this.repository = repository;
    }

    public List<RecordingMtO> findAll(){
        return repository.findAll();
    }

    public List<RecordingMtO> findBySubjectMtO(SubjectMtO subject){
        return repository.findBySubject(subject);
    }

    public RecordingMtO save(RecordingMtO recordingMtO){
        return repository.save(recordingMtO);
    }
}
