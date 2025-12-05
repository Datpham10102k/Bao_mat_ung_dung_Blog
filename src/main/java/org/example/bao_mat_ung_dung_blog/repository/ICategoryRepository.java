package org.example.bao_mat_ung_dung_blog.repository;

import org.example.bao_mat_ung_dung_blog.model.Category;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ICategoryRepository extends CrudRepository<Category, Long> {
}
