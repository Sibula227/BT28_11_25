package com.yourorg.videosite.repository;
import com.yourorg.videosite.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
