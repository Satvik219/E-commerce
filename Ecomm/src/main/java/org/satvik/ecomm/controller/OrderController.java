package org.satvik.ecomm.controller;

import org.satvik.ecomm.dto.OrderDTO;
import org.satvik.ecomm.entities.OrderRequest;
import org.satvik.ecomm.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/place-order/{userid}")
    public OrderDTO placeOrder(@PathVariable Long userid,@RequestBody OrderRequest orderRequest) {
        return orderService.placeOrder(userid,orderRequest.getProductQuantities(),orderRequest.getTotalAmount());

    }

    @GetMapping("/all-orders")
    public List<OrderDTO> getAllOrders() {
        return orderService.getAllOrders();
    }

    @GetMapping("/user/{userid}")
    public List<OrderDTO> getOrdersByUserid(@PathVariable Long userid) {
        return orderService.getOrderByUser(userid);
    }
}
