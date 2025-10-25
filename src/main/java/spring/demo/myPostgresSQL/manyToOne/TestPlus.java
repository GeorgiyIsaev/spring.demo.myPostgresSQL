package spring.demo.myPostgresSQL.manyToOne;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

@Component
public class TestPlus {
    private final TestManyToOne testManyToOne;

    public TestPlus(TestManyToOne testManyToOne) {
        this.testManyToOne = testManyToOne;
    }

//    @PostConstruct
//    private void Init(){
//       testManyToOne.printRecordingBySubject("pass19920");
//    }
}
