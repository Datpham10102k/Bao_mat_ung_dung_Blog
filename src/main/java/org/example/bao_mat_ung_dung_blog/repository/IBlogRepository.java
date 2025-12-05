package org.example.bao_mat_ung_dung_blog.repository;

import org.example.bao_mat_ung_dung_blog.model.Blog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IBlogRepository extends JpaRepository<Blog, Long> {

    // Tìm blog theo tiêu đề (ignore case) with paging
    Page<Blog> findByTitleContainingIgnoreCase(String title, Pageable pageable);

    // Tìm blog theo categoryId with paging
    Page<Blog> findByCategoryId(Long categoryId, Pageable pageable);

    Page<Blog> findAll(Pageable pageable);

    List<Blog> findByTitleContaining(String keyword);

    // JpaRepository already provides: Page<Blog> findAll(Pageable pageable);
}
