package org.satvik.ecomm.service;

import org.satvik.ecomm.dto.OrderDTO;
import org.satvik.ecomm.dto.OrderItemDTO;
import org.satvik.ecomm.entities.OrderItems;
import org.satvik.ecomm.entities.Orders;
import org.satvik.ecomm.entities.Product;
import org.satvik.ecomm.entities.User;
import org.satvik.ecomm.repository.OrderRepository;
import org.satvik.ecomm.repository.ProductRepository;
import org.satvik.ecomm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private OrderRepository orderRepository;

    public OrderDTO placeOrder(Long userid, Map<Long, Integer> productQuantities, double totalAmount) {
        User user= userRepository.findById(userid)
                .orElseThrow(()->new RuntimeException("user not found"));

        Orders orders=new Orders();
        orders.setUser(user);
        orders.setOrderdate(new Date());
        orders.setStatus("Pending");
        orders.setTotalAmount(totalAmount);

        List<OrderItems>  orderItems=new ArrayList<>();
        List<OrderItemDTO>  orderItemsDTO=new ArrayList<>();

        for(Map.Entry<Long, Integer> entry:productQuantities.entrySet()){
            Product product = productRepository.findById(entry.getKey())
                    .orElseThrow(()->new RuntimeException("product not found"));

            OrderItems orderItem=new OrderItems();
            orderItem.setProduct(product);
            orderItem.setOrder(orders);
            orderItem.setQuantity(entry.getValue());
            orderItems.add(orderItem);

            orderItemsDTO.add(new OrderItemDTO(product.getName(),product.getPrice(),entry.getValue()));

        }
        orders.setOrderItems(orderItems);
        Orders saveorder= orderRepository.save(orders);
        
        return new OrderDTO(saveorder.getId(), saveorder.getTotalAmount(),
                saveorder.getStatus(), saveorder.getOrderdate(), user.getName(), user.getEmail(), orderItemsDTO);
    }

    public  List<OrderDTO> getAllOrders(){
        List<Orders> orders = orderRepository.findAllOrdersWithUsers();
        return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private OrderDTO convertToDTO(Orders orders) {
        List<OrderItemDTO> orderItems= orders.getOrderItems().stream().map(item-> new OrderItemDTO(
                item.getProduct().getName(),
                item.getProduct().getPrice(),
                item.getQuantity())).collect(Collectors.toList());

        return new OrderDTO(
                orders.getId(), orders.getTotalAmount(),
                orders.getStatus(), orders.getOrderdate(),orderItems
        );
    }

    public List<OrderDTO> getOrderByUser(Long userid) {
        Optional<User> userOp = userRepository.findById(userid);
        if(userOp.isEmpty()){
            throw new RuntimeException("user not found");
        }
        User user=userOp.get();
        List<Orders> orderList = orderRepository.findByUser(user);
        return orderList.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
}
