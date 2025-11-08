package com.abhay.Ecomm.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.abhay.Ecomm.model.Orders;
import com.abhay.Ecomm.model.User;

public interface OrderRepository extends JpaRepository<Orders, Long>{
	
	@Query("Select o from Orders o join FETCH o.user")
	List<Orders> findAllOrdersWithUsers();

	List<Orders> findByUser(User user);

}
