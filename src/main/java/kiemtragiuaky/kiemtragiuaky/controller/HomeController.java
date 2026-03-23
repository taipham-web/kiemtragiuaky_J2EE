package kiemtragiuaky.kiemtragiuaky.controller;

import kiemtragiuaky.kiemtragiuaky.entity.Category;
import kiemtragiuaky.kiemtragiuaky.entity.Course;
import kiemtragiuaky.kiemtragiuaky.entity.Enrollment;
import kiemtragiuaky.kiemtragiuaky.entity.Student;
import kiemtragiuaky.kiemtragiuaky.repository.EnrollmentRepository;
import kiemtragiuaky.kiemtragiuaky.repository.StudentRepository;
import kiemtragiuaky.kiemtragiuaky.service.CategoryService;
import kiemtragiuaky.kiemtragiuaky.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/")
    public String index(Model model, 
                        @RequestParam(value = "page", defaultValue = "1") int pageNo,
                        @RequestParam(value = "keyword", required = false) String keyword,
                        @RequestParam(value = "categoryId", required = false) Long categoryId,
                        Principal principal) {
        int pageSize = 6;
        Page<Course> page = courseService.findPaginatedAndSearch(pageNo, pageSize, keyword, categoryId);
        List<Course> listCourses = page.getContent();

        model.addAttribute("currentPage", pageNo);
        model.addAttribute("totalPages", page.getTotalPages());
        model.addAttribute("totalItems", page.getTotalElements());
        model.addAttribute("listCourses", listCourses);
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        
        model.addAttribute("categories", categoryService.findAll());

        List<Long> enrolledCourseIds = new ArrayList<>();
        if (principal != null) {
            String username = principal.getName();
            Student student = studentRepository.findByUsername(username);
            if (student != null) {
                List<Enrollment> enrollments = enrollmentRepository.findByStudent(student);
                enrolledCourseIds = enrollments.stream()
                        .map(e -> e.getCourse().getId())
                        .collect(Collectors.toList());
            }
        }
        model.addAttribute("enrolledCourseIds", enrolledCourseIds);

        return "index";
    }
}
