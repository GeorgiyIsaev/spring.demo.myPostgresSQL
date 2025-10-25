package spring.demo.myPostgresSQL.manyToOne.service;

import jakarta.persistence.criteria.CriteriaBuilder;
import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;
import spring.demo.myPostgresSQL.manyToOne.repository.RecordingMtORepository;
import spring.demo.myPostgresSQL.manyToOne.repository.SubjectMtORepository;

import java.util.List;

@Service
public class MtoSubjectAndRecordingService {
    private final SubjectMtORepository subjectMtORepository;
    private final RecordingMtORepository recordingMtORepository;

    public MtoSubjectAndRecordingService(
            SubjectMtORepository subjectMtORepository,
            RecordingMtORepository recordingMtORepository) {
        this.subjectMtORepository = subjectMtORepository;
        this.recordingMtORepository = recordingMtORepository;
    }

    public List<SubjectMtO> findAllSubject(){
        return subjectMtORepository.findAll();
    }
    public List<RecordingMtO> findAllRecording(){
        return recordingMtORepository.findAll();
    }




    public SubjectMtO findByUserName(String username){
        return subjectMtORepository.findByUsernameId(username);
    }

    public SubjectMtO save(SubjectMtO subject){
        return subjectMtORepository.save(subject);
    }

    public SubjectMtO findSubjectById(int index){
        return subjectMtORepository.findById(index).get();
    }

    public void deleteSubject(int index){
        SubjectMtO subjectMtO = subjectMtORepository.findById(index).get();
        subjectMtORepository.delete(subjectMtO);
    }
}
