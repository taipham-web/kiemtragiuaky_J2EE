package kiemtragiuaky.kiemtragiuaky.service;

import kiemtragiuaky.kiemtragiuaky.entity.Course;
import org.springframework.data.domain.Page;
import java.util.List;

public interface CourseService {
    Page<Course> findPaginated(int pageNo, int pageSize);
    Page<Course> findPaginatedAndSearch(int pageNo, int pageSize, String keyword, Long categoryId);
    List<Course> findAll();
    void saveCourse(Course course);
    Course getCourseById(Long id);
    void deleteCourseById(Long id);
}

