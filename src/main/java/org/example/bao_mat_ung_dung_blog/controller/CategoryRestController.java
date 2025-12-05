package org.example.bao_mat_ung_dung_blog.controller;

import org.example.bao_mat_ung_dung_blog.model.Category;
import org.example.bao_mat_ung_dung_blog.service.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/categories")
public class CategoryRestController {

    @Autowired
    private ICategoryService categoryService;

    // 1. Xem danh sách category
    @GetMapping
    public Iterable<Category> getAllCategories() {
        return categoryService.findAll();
    }
}