package com.nitesh.CryptoTreading.request;

import com.nitesh.CryptoTreading.domain.OrderType;
import lombok.Data;

@Data
public class CreateOrderRequest {
    private String coinId;
    private double quantity;
    private OrderType orderType;

}
