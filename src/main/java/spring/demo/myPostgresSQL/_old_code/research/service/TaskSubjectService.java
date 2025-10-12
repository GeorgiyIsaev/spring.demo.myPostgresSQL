//package spring.demo.myPostgresSQL.research.service;
//
//import jakarta.annotation.PostConstruct;
//import org.springframework.stereotype.Service;
//import spring.demo.myPostgresSQL.research.dataMtM.TestSubject;
//import spring.demo.myPostgresSQL.research.repository.TestSubjectRepository;
//
//import java.util.List;
//
//@Service
//public class TaskSubjectService {
//    private final TestSubjectRepository testSubjectRepository;
//
//    public TaskSubjectService(TestSubjectRepository testSubjectRepository) {
//        this.testSubjectRepository = testSubjectRepository;
//    }
//
//    @PostConstruct
//    public void init() {
//        // printAll();
//        //  addSubject("Один23", "AK");
//    }
//
//    public void printAll() {
//        System.out.println("printAll");
//        List<TestSubject> testSubjects = testSubjectRepository.findAll();
//        if (testSubjects.isEmpty()) {
//            System.out.println("isEmpty()");
//            return;
//        }
//        System.out.println(testSubjects);
//    }
//
//
//    public void addSubject(String firstName, String lastName) {
//        TestSubject testSubject = new TestSubject("ident12121", firstName, lastName);
//        TestSubject save = testSubjectRepository.save(testSubject);
//        System.out.println(save);
//    }
//}
