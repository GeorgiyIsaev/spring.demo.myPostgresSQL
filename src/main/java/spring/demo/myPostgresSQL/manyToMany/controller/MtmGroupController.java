package spring.demo.myPostgresSQL.manyToMany.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import spring.demo.myPostgresSQL.manyToMany.data.GroupResearchMtM;
import spring.demo.myPostgresSQL.manyToMany.data.SubjectMtM;
import spring.demo.myPostgresSQL.manyToMany.service.GroupMtMService;

@Controller
@RequestMapping("/mtm/group")
public class MtmGroupController {
    private final GroupMtMService groupMtMService;

    public MtmGroupController(GroupMtMService groupMtMService) {
        this.groupMtMService = groupMtMService;
    }

    @GetMapping()
    public String showGroup(Model model){
        model.addAttribute("groups", groupMtMService.findALl());

        return "mtm/group/groups";
    }

    @GetMapping("/{id}")
    public String showIndex(
            @PathVariable("id") int id,
            Model model){
        GroupResearchMtM groupResearchMtM = groupMtMService.findById(id);
        model.addAttribute("group", groupResearchMtM);
        model.addAttribute("subjects", groupResearchMtM.getSubjects());

        return "mtm/group/show";
    }


    @GetMapping("/create")
    public String newSubject(Model model){
        model.addAttribute("group", new GroupResearchMtM());
        return "mtm/group/new_group";
    }
    @PostMapping("/create")
    public String create(@ModelAttribute("group") GroupResearchMtM groupResearchMtM,
                         BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return  "mto/group/new_group";
        }
        groupMtMService.save(groupResearchMtM);
        return "redirect:/mtm/group";
    }

    @GetMapping("/{id}/add")
    public String newGroup(
            @PathVariable("id") int id,
            Model model){
        System.out.println("гет адд");
        model.addAttribute("subject", new SubjectMtM());
        model.addAttribute("id", id);
        return "mtm/group/add_subject";
    }
    @PostMapping("/{id}/add")
    public String addGroup(
            @PathVariable("id") int idSubject,
            @ModelAttribute("subject") SubjectMtM subjectMtM,
            BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return  "mto/group/add_subject";
        }
        groupMtMService.addSubjectToID(idSubject, subjectMtM.getUsernameId());
        return "redirect:/mtm/group";
    }

    @GetMapping("/{id}/edit")
    public String editGroup(
            @PathVariable("id") int id,
            Model model){
        GroupResearchMtM groupResearchMtM = groupMtMService.findById(id);
        model.addAttribute("group", groupResearchMtM);
        model.addAttribute("subjects", groupResearchMtM.getSubjects());
        model.addAttribute("id", id);
        return "mtm/group/edit";
    }
    @PostMapping("/{id}/edit")
    public String updateGroup(
            @PathVariable("id") int idSubject,
            @ModelAttribute("group") GroupResearchMtM groupResearchMtM,
            BindingResult bindingResult){
        if(bindingResult.hasErrors()){
            return  "mto/group/edit";
        }
        groupMtMService.update(groupResearchMtM);

       //groupMtMService.addSubjectToID(idSubject, subjectMtM.getUsernameId());
        return "redirect:/mtm/group/{id}";
    }

    @GetMapping("/{id}/delete")
    public String deleteGet(@PathVariable("id") int id){
        groupMtMService.delete(id);
        return "redirect:/mtm/group";
    }

}
