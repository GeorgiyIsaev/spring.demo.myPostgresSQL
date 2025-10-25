package spring.demo.myPostgresSQL.manyToMany;

import jakarta.annotation.PostConstruct;
import org.hibernate.LazyInitializationException;
import org.springframework.stereotype.Component;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToMany.data.SubjectMtM;
import spring.demo.myPostgresSQL.manyToMany.service.GroupMtMService;
import spring.demo.myPostgresSQL.manyToMany.service.SubjectMtMService;

import java.util.List;

@Component
public class TestConsoleManyToMany {
    private final GroupMtMService  groupMtMService;
    private final SubjectMtMService subjectMtMService;

    public TestConsoleManyToMany(GroupMtMService groupMtMService, SubjectMtMService subjectMtMService) {
        this.groupMtMService = groupMtMService;
        this.subjectMtMService = subjectMtMService;
    }

    @PostConstruct
    private void init(){
      //  System.out.println("Test Many to Many");
     //   printAllGroup();
     //  printAllSubject();


       // System.out.println("СОЗДАНИЕ:");
//GroupResearchMtM groupResearchMtM = createGroup("Расчетная группа", "Для проведения тестов");
     //   printGroup("Базовая группа");
//printGroup("Расчетная группа");
    //    SubjectMtM subjectMtM = createSubject("ОБЪЕКТ17", "Варенков");
      //  printSubject("ОБЪЕКТ17");


//        System.out.println("ДОБАВЛЕНИЕ:");
//        GroupResearchMtM groupToAddSub = addSubjectToGroup(groupResearchMtM, subjectMtM);
//        printSubject("ОБЪЕКТ17");
//        printGroup("Базовая группа");


     //   System.out.println("Изменение:");
    //    SubjectMtM subjectChange = changeSubject("ОБЪЕКТ24", "Никодим", 80);
    //    printSubject("ОБЪЕКТ24");
    }

    public void printAllGroup(){
        List<GroupResearchMtM> groups = groupMtMService.findALl();
        System.out.println("Показать все группы:");
        for (GroupResearchMtM group : groups){
            System.out.println(group);
        }
    }

    public void printAllSubject(){
        List<SubjectMtM> subjects = subjectMtMService.findALl();
        System.out.println("Показать всех испытуемых:");
        for (SubjectMtM subject : subjects){
            System.out.println(subject);
        }
    }

    public GroupResearchMtM createGroup(String nameGroup, String information){
        GroupResearchMtM group = groupMtMService.findGroup(nameGroup);
        if(group != null){
            System.out.println("Групп " + nameGroup + " уже есть!");
        }
        else{
            group = new GroupResearchMtM(nameGroup, information);
            groupMtMService.save(group);
        }
        return group;
    }

    public GroupResearchMtM addSubjectToGroup(GroupResearchMtM group, SubjectMtM subjectMtM){
        if(group == null || subjectMtM == null ){
            System.out.println("Нет группы или Испытуемого");
            return null;
        }
        for(GroupResearchMtM groupFor : subjectMtM.getGroupResearchMtMS()){
            if(groupFor.getName().equalsIgnoreCase(group.getName())){
                System.out.println("Этот испытуемый уже участник группы");
                return group;
            }
        }
        System.out.println("Добавляем испытуемого");
        group.addSubject(subjectMtM);
        System.out.println("Испытуемый добавлен!");
        return groupMtMService.save(group);
    }

    public SubjectMtM createSubject(String username, String firsName){
        SubjectMtM subjectMtM = subjectMtMService.findByUsernameId(username);
        if(subjectMtM != null){
            System.out.println("Найден " + subjectMtM + ", добавляем его в исследовательскою группу");
        }
        else{
            subjectMtM = new SubjectMtM(username, firsName);
        }
        return subjectMtM;
    }



    public void printGroup(GroupResearchMtM groupResearchMtM){
        if(groupResearchMtM == null){
            System.out.println("Нет группы для демонстрации");
            return ;
        }
        System.out.println(groupResearchMtM);
        try {
            for (SubjectMtM subjectMtM : groupResearchMtM.getSubjects()){
                System.out.println(subjectMtM);
            }
        } catch (LazyInitializationException e) {
            System.out.println("LazyInitializationException" + e);
        }
    }
    public void printGroup(String nameGroup){
        GroupResearchMtM group = groupMtMService.findGroup(nameGroup);
        if(group == null){
            System.out.println("Групп " + nameGroup + " не найдена!");
        }
        else{
            printGroup(group);
        }
    }

    public void printSubject(String username){
        SubjectMtM subjectMtM = subjectMtMService.findByUsernameId(username);
        if(subjectMtM == null){
            System.out.println("Испытуемый " + username + ", не найден!");
        }
        else{
            System.out.println(subjectMtM);
            for (GroupResearchMtM groupResearchMtM : subjectMtM.getGroupResearchMtMS()){
                System.out.println(groupResearchMtM);
            }
        }
    }


    public SubjectMtM changeSubject(String username, String firsName, Integer weight){
        SubjectMtM subjectMtM = subjectMtMService.findByUsernameId(username);
        if(subjectMtM == null) {
            System.out.println("Не найден: " + username );
           // subjectMtM = new SubjectMtM(username, firsName);
           // subjectMtM.setWeight(weight);
            return null;
        }
        else{
            subjectMtM.setFirstName(firsName);
            subjectMtM.setWeight(weight);
            return subjectMtMService.save(subjectMtM);
        }
    }
}
