package org.example.bao_mat_ung_dung_blog.service;

import org.example.bao_mat_ung_dung_blog.model.Category;

import java.util.Optional;

public interface ICategoryService {
    Iterable<Category> findAll();

    Optional<Category> findById(Long id);

    void save(Category category);

    void remove(Long id);
}
