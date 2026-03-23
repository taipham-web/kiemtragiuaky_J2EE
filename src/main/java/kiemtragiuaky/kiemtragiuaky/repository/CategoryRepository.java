package kiemtragiuaky.kiemtragiuaky.repository;

import kiemtragiuaky.kiemtragiuaky.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
}
