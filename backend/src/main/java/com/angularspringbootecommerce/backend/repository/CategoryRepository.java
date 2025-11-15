package com.angularspringbootecommerce.backend.repository;

import com.angularspringbootecommerce.backend.models.mysql.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category,Long> {

}
