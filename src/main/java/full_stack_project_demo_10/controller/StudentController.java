package full_stack_project_demo_10.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import full_stack_project_demo_10.model.Student;
import full_stack_project_demo_10.service.Studentservice;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private Studentservice service;

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", service.getall());
        model.addAttribute("student", new Student());
        return "students";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Student student) {
        service.save(student);
        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Student s = service.getbyid(id);
        if (s == null) {
            return "redirect:/students";
        }
        model.addAttribute("student", s);
        return "edit";   // MATCHES edit.html
    }



    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/students";
    }

}
