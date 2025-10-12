//package spring.demo.myPostgresSQL.research.service;
//
//import jakarta.transaction.Transactional;
//import org.springframework.stereotype.Service;
//import spring.demo.myPostgresSQL.research.dataMtM.ResearchGroup;
//import spring.demo.myPostgresSQL.research.repository.GroupRepository;
//
//import java.util.List;
//
//
//@Service
//public class GroupService {
//    GroupRepository groupRepository;
//
//    public GroupService(GroupRepository groupRepository) {
//        this.groupRepository = groupRepository;
//    }
//
//
//    public ResearchGroup createGroup(String name, String info){
//        ResearchGroup researchGroup = new ResearchGroup();
//        researchGroup.setName(name);
//        researchGroup.setInformation(info);
//        return groupRepository.save(researchGroup);
//    }
//
//    public ResearchGroup save(ResearchGroup researchGroup){
//        return groupRepository.save(researchGroup);
//    }
//
//    @Transactional
//    public List<ResearchGroup> findAll(){
//        return groupRepository.findAll();
//    }
//
//    public ResearchGroup findByNumber(String number){
//       return groupRepository.findByNumber(number);
//    }
//
//}
