package spring.demo.myPostgresSQL.manyToMany.service;

import org.springframework.stereotype.Service;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToMany.repository.GroupMtMRepository;

import java.util.List;

@Service
public class GroupMtMService {

    public final GroupMtMRepository groupMtMRepository;

    public GroupMtMService(GroupMtMRepository groupMtMRepository) {
        this.groupMtMRepository = groupMtMRepository;
    }

    public List<GroupResearchMtM> findALl(){
        return groupMtMRepository.findAll();
    }

    public GroupResearchMtM findGroup(String nameGroup){
        return groupMtMRepository.findByName(nameGroup);
    }
    public GroupResearchMtM save(GroupResearchMtM groupResearchMtM){
        return groupMtMRepository.save(groupResearchMtM);
    }
}
