package kiemtragiuaky.kiemtragiuaky.service.impl;

import kiemtragiuaky.kiemtragiuaky.entity.Category;
import kiemtragiuaky.kiemtragiuaky.repository.CategoryRepository;
import kiemtragiuaky.kiemtragiuaky.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
}
