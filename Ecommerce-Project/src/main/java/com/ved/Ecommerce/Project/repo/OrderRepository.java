package com.ved.Ecommerce.Project.repo;

import com.ved.Ecommerce.Project.model.Orders;
import com.ved.Ecommerce.Project.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepository extends JpaRepository<Orders,Long> {

    @Query(value = "SELECT o from Orders o JOIN FETCH o.user", nativeQuery = true)
    List<Orders> findAllOrdersWithUsers();

    List<Orders> findByUser(User user);
}
