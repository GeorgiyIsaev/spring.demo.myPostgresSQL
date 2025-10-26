package spring.demo.myPostgresSQL.manyToOne.service;

import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;
import spring.demo.myPostgresSQL.manyToOne.repository.RecordingMtORepository;
import spring.demo.myPostgresSQL.manyToOne.repository.SubjectMtORepository;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;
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
    public RecordingMtO findRecordingById(int index){
        return recordingMtORepository.findById(index).get();
    }

    public void deleteSubject(int index){
        SubjectMtO subjectMtO = subjectMtORepository.findById(index).get();
        for(RecordingMtO recordingMtO : subjectMtO.getRecordings()){
            recordingMtORepository.delete(recordingMtO);
        }
        subjectMtORepository.delete(subjectMtO);
    }

    public void updateRecording(int id, RecordingMtO recordingMtO) {
        RecordingMtO findRecording =  recordingMtORepository.findById(id).get();
        findRecording.setInfo(recordingMtO.getInfo());
        findRecording.setFixationTime(recordingMtO.getFixationTime());
        findRecording.setInstantDate(Instant.now());
        findRecording.setTime(LocalTime.now());
        findRecording.setLocalDate(LocalDate.now());

        recordingMtORepository.save(findRecording);
    }

    public void deleteRecording(int index){
        RecordingMtO recordingMtO = recordingMtORepository.findById(index).get();
        recordingMtORepository.delete(recordingMtO);

    }

    public void addRecordingToSubject(int idSubject, RecordingMtO recordingMtO) {
        SubjectMtO subjectMtO = subjectMtORepository.findById(idSubject).get();
        recordingMtO.setSubject(subjectMtO);
        recordingMtO.setId(null);
        System.out.println(recordingMtO);
        recordingMtORepository.save(recordingMtO);
    }
}
