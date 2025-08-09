package org.satvik.ecomm.repository;

import org.satvik.ecomm.entities.Orders;
import org.satvik.ecomm.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Orders, Long> {
    @Query("select o from Orders o Join Fetch o.user ")
    List<Orders> findAllOrdersWithUsers();

    List<Orders> findByUser(User user);
}
