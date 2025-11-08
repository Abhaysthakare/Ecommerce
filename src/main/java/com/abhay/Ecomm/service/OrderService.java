package com.abhay.Ecomm.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.abhay.Ecomm.dto.OrderDto;
import com.abhay.Ecomm.dto.OrderItemDTO;
import com.abhay.Ecomm.model.OrderItem;
import com.abhay.Ecomm.model.Orders;
import com.abhay.Ecomm.model.Product;
import com.abhay.Ecomm.model.User;
import com.abhay.Ecomm.repo.OrderRepository;
import com.abhay.Ecomm.repo.ProductRepository;
import com.abhay.Ecomm.repo.UserRepository;

@Service
public class OrderService {
	@Autowired
	private UserRepository userRepository;
	@Autowired
	private ProductRepository productRepository;
	@Autowired
	private OrderRepository orderRepository;
	public OrderDto placeOrder(Long userId, Map<Long, Integer> productQuantities, double totalAmount) {
		// TODO Auto-generated method stub
		User user=userRepository.findById(userId).orElseThrow(()-> new RuntimeException("User not found"));
		Orders orders=new Orders();
		orders.setUser(user);
		orders.setOrderDate(new Date());
		orders.setStatus("Pending");
		orders.setTotalAmount(totalAmount);
		
		List<OrderItem> orderItems=new ArrayList<>();
		List<OrderItemDTO> orderItemDTOs=new ArrayList<>();
		for(Map.Entry<Long,Integer> entry:productQuantities.entrySet()) {
			Product product= productRepository.findById(entry.getKey()).orElseThrow(()->new RuntimeException("Product Not Found"));
			
			OrderItem orderItem=new OrderItem();
			orderItem.setOrder(orders);
			orderItem.setProduct(product);
			orderItem.setQuantity(entry.getValue());
			orderItems.add(orderItem);
			orderItemDTOs.add(new OrderItemDTO(product.getName(), product.getPrice(),entry.getValue()));
		}
		orders.setOrderitems(orderItems);
		Orders saveOrder=orderRepository.save(orders);
		return new OrderDto(saveOrder.getId(),saveOrder.getTotalAmount(),
				saveOrder.getStatus(),saveOrder.getOrderDate(),orderItemDTOs);
		
	}
	public List<OrderDto> getAllOrders() {
		// TODO Auto-generated method stub
		List<Orders> orders=orderRepository.findAllOrdersWithUsers();
		return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
	}
	private OrderDto convertToDTO(Orders orders) {
		List<OrderItemDTO> orderItems =orders.getOrderitems().stream().map(item->new OrderItemDTO(item.getProduct().getName(),
				item.getProduct().getPrice(),
				item.getQuantity())).collect(Collectors.toList());
		return new OrderDto(orders.getId(),orders.getTotalAmount(),orders.getStatus(),
				orders.getOrderDate(),orders.getUser()!=null?orders.getUser().getName():"Unknown",orders.getUser()!=null?orders.getUser().getEmail():"Unknown",orderItems);
	}
	public List<OrderDto> getOrderByUser(Long userId) {
		// TODO Auto-generated method stub
		Optional<User> userOp=userRepository.findById(userId);
		if(userOp.isEmpty()) {
			throw new RuntimeException("user not found");
		}
		User user=userOp.get();
		List<Orders> orderList=orderRepository.findByUser(user);
		return orderList.stream().map(this::convertToDTO).collect(Collectors.toList());
	}

}
