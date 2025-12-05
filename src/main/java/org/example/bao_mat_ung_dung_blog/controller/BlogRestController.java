package org.example.bao_mat_ung_dung_blog.controller;

import org.example.bao_mat_ung_dung_blog.model.Blog;
import org.example.bao_mat_ung_dung_blog.service.IBlogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin("*") // Cho phép frontend từ bất kỳ origin nào
@RequestMapping("/api/blogs")
public class BlogRestController {

    @Autowired
    private IBlogService blogService;

    /**
     * 1️⃣ Lấy tất cả blog phân trang
     * Ví dụ: GET /api/blogs?page=0&size=5
     */
    @GetMapping
    public ResponseEntity<Page<Blog>> getAllBlogs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Blog> blogs = blogService.findAll(pageable);

        // luôn trả 200 OK kể cả khi rỗng
        return ResponseEntity.ok(blogs);
    }

    /**
     * 2️⃣ Tìm kiếm blog theo title (có phân trang)
     * Ví dụ: GET /api/blogs/search?keyword=java&page=0&size=5
     */
    @GetMapping("/search")
    public ResponseEntity<Page<Blog>> searchBlogs(
            @RequestParam String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Blog> blogs;

        if (keyword == null || keyword.trim().isEmpty()) {
            blogs = blogService.findAll(pageable); // nếu keyword trống, trả tất cả
        } else {
            blogs = blogService.searchByTitle(keyword, pageable);
        }

        // luôn trả 200 OK
        return ResponseEntity.ok(blogs);
    }

    /**
     * 3️⃣ Lấy blog theo ID
     * Ví dụ: GET /api/blogs/1
     */
    @GetMapping("/{id}")
    public ResponseEntity<Blog> getBlogById(@PathVariable Long id) {
        return blogService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * 4️⃣ Lấy blog theo category (phân trang)
     * Ví dụ: GET /api/blogs/category/2?page=0&size=5
     */
    @GetMapping("/category/{id}")
    public ResponseEntity<Page<Blog>> getBlogsByCategory(
            @PathVariable Long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<Blog> blogs = blogService.findByCategory(id, pageable);

        return ResponseEntity.ok(blogs);
    }
}