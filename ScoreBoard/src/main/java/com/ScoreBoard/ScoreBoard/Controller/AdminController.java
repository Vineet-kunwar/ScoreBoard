package com.ScoreBoard.ScoreBoard.Controller;

import com.ScoreBoard.ScoreBoard.Dto.StudentForm;
import com.ScoreBoard.ScoreBoard.Entity.Mark;
import com.ScoreBoard.ScoreBoard.Entity.Student;
import com.ScoreBoard.ScoreBoard.Repository.StudentRepo;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.stereotype.Repository;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StudentRepo studentRepo;
    @Autowired
    private ModelMapper modelMapper;

    public AdminController(StudentRepo studentRepo, ModelMapper modelMapper) {
        this.studentRepo = studentRepo;
        this.modelMapper = modelMapper;
    }

    @RequestMapping("/add-result")
    public String addResultForm(Principal principal, Model model) {
        String name = principal.getName();
        System.out.println("LOGIN USERNAME : "+name);

        System.out.println("addresultform is running");
        StudentForm studentForm = new StudentForm();
//        studentForm.setName("Vineet ");
//        studentForm.setRollNumber("BTCSC101");

        List<String> standardOptions = new ArrayList<>();
        standardOptions.add("Class 1");
        standardOptions.add("Class 2");
        standardOptions.add("Class 3");
        standardOptions.add("Class 4");
        standardOptions.add("Class 5");
        model.addAttribute("studentForm", studentForm);
        model.addAttribute("standardOptions", standardOptions);
        model.addAttribute("name", name);
        return "admin/add_result";
    }

    @RequestMapping(value = "/add-result-submit" , method = RequestMethod.POST)
    public String processAddResultForm(
           @Valid @ModelAttribute("studentForm")
           StudentForm studentForm, BindingResult bindingResult,
           Model model
           ) {
        System.out.println("addresultform is running");
        if(bindingResult.hasErrors()){
            List<String> standardOptions = new ArrayList<>();
            standardOptions.add("Class 1");
            standardOptions.add("Class 2");
            standardOptions.add("Class 3");
            standardOptions.add("Class 4");
            standardOptions.add("Class 5");

            model.addAttribute("standardOptions", standardOptions);
            return "admin/add_result";
        }

//        convert student form to student entity :-

        Student  student = modelMapper.map(studentForm, Student.class);

//        every marks with the attach student
        List<Mark> updatedList = student.getMark().stream().map(mark -> {
            mark.setStudent(student);
            return mark;
        }).toList();

        //updated studentList
        student.setMark(updatedList);
        student.setId(UUID.randomUUID().toString());
        Student savedStudent = studentRepo.save(student);
        return "redirect:/admin/add-result?message=Student saved successfully!";
    }
}


