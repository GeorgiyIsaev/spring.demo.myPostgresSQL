package spring.demo.myPostgresSQL.manyToOne.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import spring.demo.myPostgresSQL.manyToOne.data.RecordingMtO;
import spring.demo.myPostgresSQL.manyToOne.service.MtoSubjectAndRecordingService;

@Controller
@RequestMapping("/mto/recording")
public class MtoRecordingController {
    private final MtoSubjectAndRecordingService mtoService;

    public MtoRecordingController(MtoSubjectAndRecordingService mtoService) {
        this.mtoService = mtoService;
    }

    @GetMapping()
    public String showRecording(Model model){
        model.addAttribute("recordings", mtoService.findAllRecording());
        return "mto/record/recordings";
    }

    @GetMapping("/{id}/edit")
    public String editRecording(Model model,
                              @PathVariable("id") int id){
        model.addAttribute("recording", mtoService.findRecordingById(id));
        return "mto/record/edit";
    }
    @PostMapping("/{id}")
    public String updateRecording(@PathVariable("id") int id,
                                @ModelAttribute("recording") RecordingMtO recordingMtO,
                                BindingResult bindingResult){
        mtoService.updateRecording(id, recordingMtO);
        return "redirect:/mto/recording";
    }

    @GetMapping("/{id}/delete")
    public String deleteGet(@PathVariable("id") int id){
        mtoService.deleteRecording(id);
        return "redirect:/mto/recording";
    }
}
