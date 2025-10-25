package spring.demo.myPostgresSQL.manyToOne;

import jakarta.annotation.PostConstruct;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Component;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;
import spring.demo.myPostgresSQL.manyToOne.service.RecordingService;
import spring.demo.myPostgresSQL.manyToOne.service.SubjectService;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Component
public class TestManyToOne {
    private final RecordingService recordingService;
    private final  SubjectService subjectService;

    public TestManyToOne(RecordingService recordingService, SubjectService subjectService) {
        this.recordingService = recordingService;
        this.subjectService = subjectService;
    }


    @PostConstruct
    public void init(){
       //SubjectMtO subjectMtO = createSubject("test", "rrrr");
      // printSubject(subjectMtO);


      //  testChangeByID();

//        printAllRecording();
//        printAllSubjects();

      // printRecordingBySubject("pass19920");
       // printSubjectAndRecording("pass19920");
      //  printAllSubjects();

    //  conductingTestingCreate("log12",  "Кролик");
        // conductingTestingCreate("pass19920",  "Кролик");
        //  printAllSubjects();

       //testAddAndPrint();
      //  SubjectMtO subjectRESET = getSubjectAndHimRecords("Oleg83");
      //  printSubject(subjectRESET);
       // printAllRecording();
    }

    public void testAddAndPrint() {
        System.out.println("Добавляем и выводи запись:");
        String username = "Oleg87";
        String firstname = "Олег8";
        SubjectMtO subject = findSubject(username);
        if (subject != null) {
            System.out.println("Запись уже есть повторное добавление не требуется:");

            printSubject(subject);


            return;
        }

        System.out.println("Создаем новую запись:");
        subject = createSubject(username, firstname);
        System.out.println("Показываем созданную запись:");
        printSubject(subject);

        System.out.println("Снова запрашиваем запись из SQL:");
        SubjectMtO subjectFind = findSubject(username);
        System.out.println("Показываем запрошенную запись:");
        printSubject(subjectFind);

        System.out.println("Перезаписываем рекорды для испытуемого:");
        SubjectMtO subjectRESET = getSubjectAndHimRecords(username);
        printSubject(subjectRESET);
    }




    public void printAllRecording(){
        System.out.println("\nПоказать все записи:");
        List<RecordingMtO> recordings = new ArrayList<>(recordingService.findAll());
        for (RecordingMtO recordingMtO : recordings){
            System.out.println("  " + recordingMtO);
        }
    }

    public void printRecordingBySubject(String username){
        System.out.println("\nПоказать записи username: " + username);
        SubjectMtO subjectMtO = subjectService.findByUserName(username);
        if(subjectMtO == null){
            System.out.println("Объект с username [" + username + "], не найден!");
        }
        else{
            List<RecordingMtO> recordings = new ArrayList<>(recordingService.findBySubjectMtO(subjectMtO));
            for (RecordingMtO recordingMtO : recordings){
                System.out.println(recordingMtO);
            }
            System.out.println("\n  САМ САБ");
            System.out.println(subjectMtO);
            System.out.println("\n  ЗДЕСЬ");

            System.out.println(subjectMtO.getRecordings());
        }
    }


    @Transactional
    public void printSubjectAndRecording(String username){
        System.out.println("Показать username: " + username);
        SubjectMtO subjectMtO = subjectService.findByUserName(username);
        if(subjectMtO == null){
            System.out.println("Объект с username [" + username + "], не найден!");
        }
        else{
            System.out.println("Объект subjectMtO");
            System.out.println(subjectMtO);
            System.out.println("Его записи");
            for (RecordingMtO recordingMtO : subjectMtO.getRecordings()){
                System.out.println(recordingMtO);
            }

        }
    }

    public void printAllSubjects(){
        System.out.println("Показать все subjectMtO:");
        List<SubjectMtO> subjects = subjectService.findAll();
        for(SubjectMtO subjectMtO : subjects){
            printSubject(subjectMtO);
        }
    }

    public void printSubject(SubjectMtO subjectMtO){
        try {
            System.out.println(subjectMtO);
            for (RecordingMtO recordingMtO : subjectMtO.getRecordings()) {
                System.out.println(recordingMtO);
            }
        }
        catch (Exception ex){
            System.out.println("Exception: " + ex.getMessage());
        }
    }

    public SubjectMtO getSubjectAndHimRecords(String username){
        SubjectMtO subjectMtO = subjectService.findByUserName(username);
        if(subjectMtO != null){
            subjectMtO.setRecordings(new ArrayList<>(recordingService.findBySubjectMtO(subjectMtO)));
        }
        return subjectMtO;
    }




    public void conductingTestingCreate(String uni_username, String firstName){
        SubjectMtO subjectMtO = subjectService.findByUserName(uni_username);
        if(subjectMtO != null){
            System.out.println("Объект с username: " + uni_username + " найден!");
        }
        else{
            System.out.println("Создаем объект!");
            subjectMtO = createSubject(uni_username, firstName);
        }
        System.out.println(subjectMtO);
    }


    public SubjectMtO findSubject(String userName){
        return subjectService.findByUserName(userName);
    }

    public SubjectMtO createSubject(String userName, String firstName){
        SubjectMtO subjectMtO = new SubjectMtO(userName, firstName);
        subjectMtO.addRecording(new RecordingMtO("Начало","12:22"));
        subjectMtO.addRecording(new RecordingMtO("Середина","13:30"));
        subjectMtO.addRecording(new RecordingMtO("Конец","16:00"));
        return subjectService.save(subjectMtO);
    }

    public void testChangeByID(){
        String info = "ID Запись";
        RecordingMtO recordingMtO = new RecordingMtO(info, "Сейчас");
        recordingMtO.setId(12);
        recordingService.save(recordingMtO);
        System.out.println("После переписывания рекорда");
        printAllRecording();
    }
}
