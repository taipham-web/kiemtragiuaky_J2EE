package kiemtragiuaky.kiemtragiuaky.controller;

import kiemtragiuaky.kiemtragiuaky.entity.Enrollment;
import kiemtragiuaky.kiemtragiuaky.entity.Student;
import kiemtragiuaky.kiemtragiuaky.repository.EnrollmentRepository;
import kiemtragiuaky.kiemtragiuaky.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.security.Principal;
import java.util.List;

@Controller
public class MyCoursesController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @GetMapping("/my-courses")
    public String myCourses(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/login";
        }
        
        String username = principal.getName();
        Student student = studentRepository.findByUsername(username);
        
        if (student != null) {
            List<Enrollment> enrollments = enrollmentRepository.findByStudent(student);
            model.addAttribute("enrollments", enrollments);
        }
        
        return "my-courses";
    }
}
