package com.ved.Ecommerce.Project.repo;

import com.ved.Ecommerce.Project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
