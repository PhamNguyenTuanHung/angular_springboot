package com.angularspringbootecommerce.backend.repository;

import com.angularspringbootecommerce.backend.models.mysql.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

}
