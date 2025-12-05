package org.example.bao_mat_ung_dung_blog.service;

import org.example.bao_mat_ung_dung_blog.model.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IBlogService extends IGenerateService<Blog> {

    // Paging + sorting
    Page<Blog> findAll(org.springframework.data.domain.Pageable pageable);

    // Search with paging
    Page<Blog> searchByTitle(String title, Pageable pageable);

    // Find by category id with paging
    Page<Blog> findByCategory(Long categoryId, Pageable pageable);

    List<Blog> searchByTitle(String keyword);
    // Đếm tổng số blog
    long countBlogs();
}