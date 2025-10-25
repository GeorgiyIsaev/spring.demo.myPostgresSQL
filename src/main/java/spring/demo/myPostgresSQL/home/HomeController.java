package spring.demo.myPostgresSQL.home;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;


@Controller
@RequestMapping("/")
public class HomeController {

    @GetMapping()
    public String index(){
        return "redirect:/home";
    }

    @GetMapping("/home")
    public String show_subject(){
        return "home/menu";
    }
}