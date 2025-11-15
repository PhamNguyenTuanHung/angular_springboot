package com.angularspringbootecommerce.backend.repository;

import com.angularspringbootecommerce.backend.models.mysql.Role;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RoleRepository extends JpaRepository<Role, String> {

}
