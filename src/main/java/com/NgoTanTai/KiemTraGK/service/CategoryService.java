package com.NgoTanTai.KiemTraGK.service;

import com.NgoTanTai.KiemTraGK.entity.Category;
import com.NgoTanTai.KiemTraGK.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public List<Category> findAll() {
        return categoryRepository.findAll();
    }
}