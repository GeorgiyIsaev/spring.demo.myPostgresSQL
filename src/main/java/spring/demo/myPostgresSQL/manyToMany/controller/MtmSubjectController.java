package spring.demo.myPostgresSQL.manyToMany.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToMany.data.SubjectMtM;
import spring.demo.myPostgresSQL.manyToMany.service.SubjectMtMService;


@Controller
@RequestMapping("/mtm/subject")
public class MtmSubjectController {
    private final  SubjectMtMService subjectMtMService;

    public MtmSubjectController(SubjectMtMService subjectMtMService) {
        this.subjectMtMService = subjectMtMService;
    }

    @GetMapping()
    public String showSubjects(Model model){
        model.addAttribute("subjects", subjectMtMService.findALl());
        return "mtm/subject/subjects";
    }

    @GetMapping("/{id}")
    public String showIndex(
            @PathVariable("id") int id,
            Model model){
        SubjectMtM subjectMtM = subjectMtMService.findById(id);
        model.addAttribute("subject",subjectMtM);
        model.addAttribute("groups", subjectMtM.getGroupResearchMtMS());
        return "mtm/subject/show";
    }

    @GetMapping("/create")
    public String newSubject(Model model){
        model.addAttribute("subject", new SubjectMtM());
        return "mtm/subject/new_subject";
    }
    @PostMapping("/create")
    public String create(@ModelAttribute("subject") SubjectMtM subjectMtM,
                         BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return  "mtm/subject/new_subject";
        }
        subjectMtMService.save(subjectMtM);
        return "redirect:/mtm/subject";
    }


    @GetMapping("/{id}/add")
    public String newGroup(
            @PathVariable("id") int id,
            Model model){
        model.addAttribute("group", new GroupResearchMtM());
        model.addAttribute("id", id);
        return "mtm/subject/add_group";
    }
    @PostMapping("/{id}/add")
    public String addGroup(
            @PathVariable("id") int idSubject,
            @ModelAttribute("group") GroupResearchMtM groupResearchMtM,
                         BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return  "mtm/subject/add_group";
        }
        subjectMtMService.addGroupToID(idSubject, groupResearchMtM.getName());
        return "redirect:/mtm/subject";
    }


    @GetMapping("/{id}/edit")
    public String editGroup(
            @PathVariable("id") int id,
            Model model){
        SubjectMtM subjectMtM = subjectMtMService.findById(id);
        model.addAttribute("groups", subjectMtM.getGroupResearchMtMS());
        model.addAttribute("subject", subjectMtM);
        model.addAttribute("id", id);
        return "mtm/subject/edit";
    }
    @PostMapping("/{id}/edit")
    public String updateGroup(
            @PathVariable("id") int idSubject,
            @ModelAttribute("subject") SubjectMtM subjectMtM,
            BindingResult bindingResult){
        System.out.println("900");
        if(bindingResult.hasErrors()){
            return  "mtm/subject/edit";
        }

        subjectMtMService.update(subjectMtM);
        return "redirect:/mtm/subject/{id}";
    }


    @GetMapping("/{id}/delete")
    public String deleteGet(@PathVariable("id") int id){
        subjectMtMService.delete(id);
        return "redirect:/mtm/subject";
    }
}
