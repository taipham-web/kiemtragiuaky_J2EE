package kiemtragiuaky.kiemtragiuaky.repository;

import kiemtragiuaky.kiemtragiuaky.entity.Course;
import kiemtragiuaky.kiemtragiuaky.entity.Enrollment;
import kiemtragiuaky.kiemtragiuaky.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    boolean existsByStudentAndCourse(Student student, Course course);
    List<Enrollment> findByStudent(Student student);
}

