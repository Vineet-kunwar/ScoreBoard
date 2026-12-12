package com.ScoreBoard.ScoreBoard.Controller;

import com.ScoreBoard.ScoreBoard.Dto.RequestResultForm;
import com.ScoreBoard.ScoreBoard.Dto.StudentForm;
import com.ScoreBoard.ScoreBoard.Entity.Mark;
import com.ScoreBoard.ScoreBoard.Entity.Student;
import com.ScoreBoard.ScoreBoard.Repository.StudentRepo;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicReference;

@Controller
public class PageController {
    @Autowired
    private StudentRepo studentRepo;

    public PageController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

    @RequestMapping("/home")
    public String homePage(){
        System.out.println("HOME PAGE RENDERING");
        return "index";
    }

    @GetMapping("/view-result")
    public String viewResultFrom(Principal principal, Model model){

        String name = principal.getName();
        System.out.println("STUDENT CHECK THEIR RESULT " + name);
        RequestResultForm requestResultForm= new RequestResultForm();
        model.addAttribute("requestResultForm",requestResultForm);
        System.out.println("users view the result");
        return "view_Result_From";
    }

    @PostMapping("/view-result-submit")
    public String viewResult(
            @Valid @ModelAttribute RequestResultForm requestResultForm,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            return "view_Result_From";
        }
        Optional<Student> optionalStudent =
                studentRepo.findByRollNumberAndDateOfBirth(
                        requestResultForm.getRollNumber(),
                        requestResultForm.getDateOfBirth());

        if (optionalStudent.isEmpty()) {
            return "redirect:/view-result?message=studentNotFound";
        }
        Student student = optionalStudent.get();
        List<Mark> marks = student.getMark();

//        CALCULATE TOTAL OF THE MARKS RESULT !
        AtomicReference<Double> totalMarks = new AtomicReference<>(0.0);
        AtomicReference<Double> totalMaxMarks = new AtomicReference<>(0.0);

        marks.forEach(mark -> {
            totalMarks.set(totalMarks.get() + Double.parseDouble(mark.getMark()));
            totalMaxMarks.set(totalMaxMarks.get() + Double.parseDouble(mark.getMaxMark()));
        });
        double percentage = (totalMarks.get() / totalMaxMarks.get()) * 100;

        boolean passed = false;
        if(percentage >= 60) {
            passed = true;
        }

        model.addAttribute("student", student);
        model.addAttribute("marks", marks);
        model.addAttribute("percentage", percentage);
        model.addAttribute("totalMarks", totalMarks.get());
        model.addAttribute("totalMaxMarks", totalMaxMarks.get());
        model.addAttribute("passed", passed);
        model.addAttribute("currentDate", LocalDate.now().toString());

        return "view_result";
    }

    @GetMapping("/contact")
    public String contact(){
        System.out.println("client contact us !");
        return "contact";
    }

    //SPRING SECURITY RELATED

    @GetMapping("/login")
    public String loginPage(){
        return "login_page";
    }
}
