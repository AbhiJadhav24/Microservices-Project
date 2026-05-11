package com.example.orderservice.Service;

import com.example.orderservice.Client.ProductClient;
import com.example.orderservice.Client.UserClient;
import com.example.orderservice.Entity.Order;
import com.example.orderservice.Repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final UserClient userClient;
    private final ProductClient productClient;

    public Object createOrder(Order order) {

        Object user =
                userClient.getUser(order.getUserId());

        if (user instanceof String) {

            return user;
        }

        Object product =
                productClient.getProduct(order.getProductId());

        if (product == null) {

            return "Product not found";
        }

        return repository.save(order);
    }

    public List<Order> getAll() {
        return repository.findAll();
    }
}
