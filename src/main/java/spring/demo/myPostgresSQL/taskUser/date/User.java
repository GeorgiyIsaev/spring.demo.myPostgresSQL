//package spring.demo.myPostgresSQL.taskUser.date;
//
//import jakarta.persistence.*;
//
//import java.util.ArrayList;
//import java.util.List;
//
//@Entity
//@Table (name = "user")
//public class User {
//
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Integer id;
//
//    private String username;
//    private String password;
//
//    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL)
//    private List<Task> tasks = new ArrayList<>();
//
//    public User(){}
//
//    public User(Integer id, String username, String password, List<Task> tasks) {
//        this.id = id;
//        this.username = username;
//        this.password = password;
//        this.tasks = tasks;
//    }
//
//    public Integer getId() {
//        return id;
//    }
//
//    public void setId(Integer id) {
//        this.id = id;
//    }
//
//    public String getUsername() {
//        return username;
//    }
//
//    public void setUsername(String username) {
//        this.username = username;
//    }
//
//    public String getPassword() {
//        return password;
//    }
//
//    public void setPassword(String password) {
//        this.password = password;
//    }
//
//    public List<Task> getTasks() {
//        return tasks;
//    }
//
//    public void setTasks(List<Task> tasks) {
//        this.tasks = tasks;
//    }
//}
