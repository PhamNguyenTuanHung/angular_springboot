package com.angularspringbootecommerce.backend.repository;

import com.angularspringbootecommerce.backend.models.mysql.Cart;
import com.angularspringbootecommerce.backend.models.mysql.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Integer> {

    Optional<Cart> findCartByUser(User user);
}
