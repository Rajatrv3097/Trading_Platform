package com.project.trading.service;

import com.project.trading.domain.OrderType;
import com.project.trading.modal.Coin;
import com.project.trading.modal.Order;
import com.project.trading.modal.OrderItem;
import com.project.trading.modal.User;

import java.util.List;

public interface OrderService {

    Order createOrder(User user, OrderItem orderItem, OrderType orderType);

    Order getOrderById(Long orderId) throws Exception;

    List<Order> getAllOrdersofUser(Long userId,OrderType orderType,String assetSymbol);

    Order processOrder(Coin coin, double quantity, OrderType orderType,User user) throws Exception;



}
