package kiemtragiuaky.kiemtragiuaky.repository;

import kiemtragiuaky.kiemtragiuaky.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    Page<Course> findByNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Course> findByCategoryId(Long categoryId, Pageable pageable);
    Page<Course> findByNameContainingIgnoreCaseAndCategoryId(String name, Long categoryId, Pageable pageable);
}

