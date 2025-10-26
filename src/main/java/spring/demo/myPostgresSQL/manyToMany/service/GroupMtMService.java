package spring.demo.myPostgresSQL.manyToMany.service;

import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToMany.data.SubjectMtM;
import spring.demo.myPostgresSQL.manyToMany.repository.GroupMtMRepository;
import spring.demo.myPostgresSQL.manyToMany.repository.SubjectMtMRepository;

import java.util.List;

@Service
public class GroupMtMService {

    public final GroupMtMRepository groupMtMRepository;
    public final SubjectMtMRepository subjectMtMRepository;

    public GroupMtMService(GroupMtMRepository groupMtMRepository, SubjectMtMRepository subjectMtMRepository) {
        this.groupMtMRepository = groupMtMRepository;
        this.subjectMtMRepository = subjectMtMRepository;
    }

    public GroupResearchMtM findById(int id){
       return groupMtMRepository.findById(id).get();
    }
    public List<GroupResearchMtM> findALl() {
        return groupMtMRepository.findAll();
    }

    public GroupResearchMtM findGroup(String nameGroup) {
        return groupMtMRepository.findByName(nameGroup);
    }

    public GroupResearchMtM save(GroupResearchMtM groupResearchMtM) {
        if (findGroup(groupResearchMtM.getName()) == null) {
            return groupMtMRepository.save(groupResearchMtM);
        }
        return null;
    }

    public void addSubjectToID(int idGroup, String usernameId) {
        SubjectMtM subjectFind = subjectMtMRepository.findByUsernameId(usernameId);
        GroupResearchMtM groupFind = groupMtMRepository.findById(idGroup).get();
        if (subjectFind == null) {
            subjectFind = new SubjectMtM();
            subjectFind.setUsernameId(usernameId);
        }
        groupFind.addSubject(subjectFind);
        groupMtMRepository.save(groupFind);
    }

    public void update(GroupResearchMtM groupResearchMtM) {
        GroupResearchMtM groupFind = groupMtMRepository.findById(groupResearchMtM.getId()).get();
        groupFind.setName(groupResearchMtM.getName());
        groupFind.setInformation(groupResearchMtM.getInformation());
        groupMtMRepository.save(groupFind);
    }

    public void delete(int id) {
        GroupResearchMtM groupFind = groupMtMRepository.findById(id).get();
        groupMtMRepository.delete(groupFind);
    }
}
