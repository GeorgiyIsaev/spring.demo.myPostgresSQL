package spring.demo.myPostgresSQL.manyToOne.controller;


import org.springframework.stereotype.Controller;

import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;
import spring.demo.myPostgresSQL.manyToOne.data.SubjectMtO;
import spring.demo.myPostgresSQL.manyToOne.service.MtoSubjectAndRecordingService;

@Controller
@RequestMapping("/mto")
public class MtoSubjectController {

    private final MtoSubjectAndRecordingService mtoService;

    public MtoSubjectController(MtoSubjectAndRecordingService mtoService) {
        this.mtoService = mtoService;
    }


    @GetMapping()
    public String showSubjects(Model model){
        model.addAttribute("subjects", mtoService.findAllSubject());
        System.out.println("All");
        return "mto/subject/subjects";
    }


//    @GetMapping("/record/{id}")
//    public String indexSubject(@PathVariable("id") int id,
//                               Model model){
//
//
//        return "mto/record/index";
//    }

    @GetMapping("/subject/{id}")
    public String indexRecord(@PathVariable("id") int id,
                              Model model){
        //человек по id
        System.out.println("id");

        SubjectMtO subjectMtO =  mtoService.findSubjectById(id);
        model.addAttribute("subject", subjectMtO);
        model.addAttribute("recordings", subjectMtO.getRecordings());
        System.out.println("rec");
        System.out.println(subjectMtO.getRecordings());
        return "mto/subject/index";
    }

    @GetMapping("/subject/{id}/edit")
    public String editSubject(Model model,
                             @PathVariable("id") int id){
        model.addAttribute("subject", mtoService.findSubjectById(id));
        return "mto/subject/edit";
    }
    @PostMapping("/subject/{id}")
    public String updateSubject(@PathVariable("id") int id,
                         @ModelAttribute("subject") SubjectMtO subjectMtO,
                         BindingResult bindingResult){
//        System.out.println("UP");
//        if(bindingResult.hasErrors()){
//            return  "mto/subject/edit"";
//        }
        mtoService.save(subjectMtO);
        return "redirect:/mto";
    }

    @GetMapping("/subject/create")
    public String newSubject(Model model){
        model.addAttribute("subject", new SubjectMtO());
        return "mto/subject/new_subject";
    }
    @PostMapping("/subject/create")
    public String create(@ModelAttribute("person") SubjectMtO subjectMtO,
                         BindingResult bindingResult){
//        if(bindingResult.hasErrors()){
//            return  "mto/subject/new_subject";
//        }
        mtoService.save(subjectMtO);
        return "redirect:/mto";
    }

    @GetMapping("/subject/{id}/delete")
    public String deleteGet(@PathVariable("id") int id){
        mtoService.deleteSubject(id);
        return "redirect:/mto";
    }


    @GetMapping("/subject/{id}/add")
    public String newRecording(
            @PathVariable("id") int id,
            Model model){
        model.addAttribute("recording", new RecordingMtO());
        model.addAttribute("subject", mtoService.findSubjectById(id));
        return "mto/record/new_record";
    }
    @PostMapping("/subject/{id}/add")
    public String createRecording(
            @PathVariable("id") int idSubject,
            @ModelAttribute("person") RecordingMtO recordingMtO,
            BindingResult bindingResult){
//        SubjectMtO subjectMtO =  mtoService.findSubjectById(id);
//        subjectMtO.addRecording(recordingMtO);
//        if(bindingResult.hasErrors()){
//            return  "mto/subject/new_subject";
//        }
       // mtoService.save(subjectMtO);
        mtoService.addRecordingToSubject(idSubject, recordingMtO);
        return "redirect:/mto";
    }
}
