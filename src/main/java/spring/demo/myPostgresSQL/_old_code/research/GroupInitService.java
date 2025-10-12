//package spring.demo.myPostgresSQL.research;
//
//import jakarta.annotation.PostConstruct;
//import org.springframework.stereotype.Service;
//import spring.demo.myPostgresSQL.research.dataMtM.RecordingMtO;
//import spring.demo.myPostgresSQL.research.dataMtM.ResearchGroup;
//
//@Service
//public class GroupInitService {
//    GroupService groupService;
//
//    public GroupInitService(GroupService groupService) {
//        this.groupService = groupService;
//    }
//
//    @PostConstruct
//    public void init(){
//       testAuto();
//    }
//
//    public void testAuto(){
//        String numberGroup = "Group12-52";
//
//     //   ResearchGroup group = findGroupForNumber(numberGroup);
//
//        ResearchGroup group = (ResearchGroup) groupService.findByNumber(numberGroup);
//        if (group == null) {
//            group = new ResearchGroup(numberGroup, "Образцовая группа", "Образец");
//        }
//
//
//        System.out.println(group.toString());
//       String passIdentification1 = "G12jjwR2";
//        group.addTestSubject(passIdentification1, "Виктор", "Сидорович");
//        group.getTestSubject(passIdentification1).addRecording(new RecordingMtO("Запись1", "12:23"));
//        group.getTestSubject(passIdentification1).addRecording(new RecordingMtO("Фиксация", "12:24"));
//        group.getTestSubject(passIdentification1).addRecording(new RecordingMtO("Постановление", "12:25"));
//
//        String passIdentification2 = "G1244jjwR2";
//        group.addTestSubject(passIdentification2, "Дмитрий", "Анатольевич");
//        group.getTestSubject(passIdentification2).addRecording(new RecordingMtO("Запись1", "12:23"));
//        group.getTestSubject(passIdentification2).addRecording(new RecordingMtO("Фиксация", "12:24"));
//        group.getTestSubject(passIdentification2).addRecording(new RecordingMtO("Постановление", "12:25"));
//
//        ResearchGroup saveGroup = groupService.save(group);
//        System.out.println("saveGroup:");
//        System.out.println(saveGroup);
//
//    }
//
////    public ResearchGroup findGroupForNumber(String numberGroup){
////        List<ResearchGroup> researchGroupList = groupService.findAll();
////        System.out.println("\nПРИНТ");
////        System.out.println(researchGroupList);
////
////        for (ResearchGroup researchGroup :researchGroupList){
////            if(researchGroup.getNumber() != null &&
////                    researchGroup.getNumber().equalsIgnoreCase(numberGroup)){
////                return researchGroup;
////            }
////        }
////        return null;
////    }
//}
