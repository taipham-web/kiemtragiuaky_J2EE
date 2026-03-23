package kiemtragiuaky.kiemtragiuaky.controller;

import kiemtragiuaky.kiemtragiuaky.entity.Course;
import kiemtragiuaky.kiemtragiuaky.entity.Enrollment;
import kiemtragiuaky.kiemtragiuaky.entity.Student;
import kiemtragiuaky.kiemtragiuaky.repository.EnrollmentRepository;
import kiemtragiuaky.kiemtragiuaky.repository.StudentRepository;
import kiemtragiuaky.kiemtragiuaky.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;
import java.time.LocalDateTime;

@Controller
@RequestMapping("/enroll")
public class EnrollController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @GetMapping("/{id}")
    public String enrollCourse(@PathVariable("id") Long id, Principal principal, RedirectAttributes redirectAttributes) {
        if (principal == null) {
            return "redirect:/login";
        }
        
        String username = principal.getName();
        Student student = studentRepository.findByUsername(username);
        Course course = courseService.getCourseById(id);

        if (enrollmentRepository.existsByStudentAndCourse(student, course)) {
            redirectAttributes.addFlashAttribute("error", "You have already enrolled in this course.");
            return "redirect:/";
        }

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrollDate(LocalDateTime.now());
        
        enrollmentRepository.save(enrollment);
        
        redirectAttributes.addFlashAttribute("success", "Enrolled in " + course.getName() + " successfully!");
        return "redirect:/";
    }
}
