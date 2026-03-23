package kiemtragiuaky.kiemtragiuaky.controller;

import kiemtragiuaky.kiemtragiuaky.dto.StudentDto;
import kiemtragiuaky.kiemtragiuaky.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/login")
    public String loginForm() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        StudentDto student = new StudentDto();
        model.addAttribute("student", student);
        return "register";
    }

    @PostMapping("/register/save")
    public String registration(@ModelAttribute("student") StudentDto studentDto,
                               BindingResult result,
                               Model model) {
        if (studentService.usernameExists(studentDto.getUsername())) {
            result.rejectValue("username", null, "Username is already registered");
        }

        if (result.hasErrors()) {
            model.addAttribute("student", studentDto);
            return "register";
        }

        studentService.saveStudent(studentDto);
        return "redirect:/register?success";
    }
}
