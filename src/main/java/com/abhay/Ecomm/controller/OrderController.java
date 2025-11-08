package com.abhay.Ecomm.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.abhay.Ecomm.dto.OrderDto;
import com.abhay.Ecomm.model.OrderRequest;
import com.abhay.Ecomm.service.OrderService;

@RestController
@RequestMapping("/orders")
@CrossOrigin
public class OrderController {
	@Autowired
	OrderService orderService;
	
	@PostMapping("/place/{userId}")
	public OrderDto placeOrder(@PathVariable Long userId,@RequestBody OrderRequest orderRequest) {
		return orderService.placeOrder(userId,orderRequest.getProductQuantities(),orderRequest.getTotalAmount());
	}
	
	@GetMapping("/all-orders")
	public List<OrderDto> getAllOrders()
	{
		return orderService.getAllOrders();
	}
	
	@GetMapping("/user/{userId}")
	public List<OrderDto> getOrderByUser(@PathVariable Long userId)
	{
		return orderService.getOrderByUser(userId);
	}
}
