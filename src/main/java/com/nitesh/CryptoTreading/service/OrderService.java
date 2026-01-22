package com.nitesh.CryptoTreading.service;

import com.nitesh.CryptoTreading.domain.OrderType;
import com.nitesh.CryptoTreading.modal.Coin;
import com.nitesh.CryptoTreading.modal.Order;
import com.nitesh.CryptoTreading.modal.OrderItem;
import com.nitesh.CryptoTreading.modal.User;

import java.util.List;

public interface OrderService {
    Order createOrder(User user, OrderItem orderItem, OrderType orderType);
    Order getOrderById(Long orderId) throws Exception;
    List<Order> getAllOrdersOfUser(Long userId,OrderType orderType,String assetSymbol);
    Order processOrder(Coin coin, double quantity,OrderType orderType,User user) throws Exception;

}
