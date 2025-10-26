package spring.demo.myPostgresSQL.manyToMany.service;

import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToMany.data.SubjectMtM;
import spring.demo.myPostgresSQL.manyToMany.repository.GroupMtMRepository;
import spring.demo.myPostgresSQL.manyToMany.repository.SubjectMtMRepository;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;

import java.util.List;

@Service
public class SubjectMtMService {
    public final GroupMtMRepository groupMtMRepository;
    public final SubjectMtMRepository subjectMtMRepository;

    public SubjectMtMService(GroupMtMRepository groupMtMRepository,
                             SubjectMtMRepository subjectMtMRepository) {
        this.groupMtMRepository = groupMtMRepository;
        this.subjectMtMRepository = subjectMtMRepository;
    }
    public SubjectMtM findById(int id){
        return  subjectMtMRepository.findById(id).get();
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

    public void addGroupToID(int idSubject, String name) {
        SubjectMtM subjectMtM = subjectMtMRepository.findById(idSubject).get();
        GroupResearchMtM groupFind = groupMtMRepository.findByName(name);
        if(groupFind != null){
            groupFind.addSubject(subjectMtM);
            groupMtMRepository.save(groupFind);
        }
        else{
            GroupResearchMtM groupResearchMtM = new GroupResearchMtM();
            groupResearchMtM.setName(name);
            groupResearchMtM.addSubject(subjectMtM);
            groupMtMRepository.save(groupResearchMtM);
        }
    }

    public void update(SubjectMtM subjectMtM) {
       // System.out.println(subjectMtM);
       // System.out.println(subjectMtM.getGroupResearchMtMS());
        SubjectMtM subjectFind = subjectMtMRepository.findById(subjectMtM.getId()).get();
        //System.out.println(subjectFind);
        //System.out.println(subjectFind.getGroupResearchMtMS());
        subjectFind.setUsernameId(subjectMtM.getUsernameId());
        subjectFind.setFirstName(subjectMtM.getFirstName());
        subjectFind.setWeight(subjectMtM.getWeight());
        subjectMtMRepository.save(subjectFind);
    }

    public void delete(int id){
        SubjectMtM subjectFind = subjectMtMRepository.findById(id).get();
        for(GroupResearchMtM groupResearchMtM : subjectFind.getGroupResearchMtMS()){
            groupResearchMtM.getSubjects().remove(subjectFind);
            groupMtMRepository.save(groupResearchMtM);
        }
        subjectMtMRepository.delete(subjectFind);
    }
}
