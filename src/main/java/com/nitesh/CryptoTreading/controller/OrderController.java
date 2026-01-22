package com.nitesh.CryptoTreading.controller;

import com.nitesh.CryptoTreading.domain.OrderType;
import com.nitesh.CryptoTreading.modal.Coin;
import com.nitesh.CryptoTreading.modal.Order;
import com.nitesh.CryptoTreading.modal.User;
import com.nitesh.CryptoTreading.request.CreateOrderRequest;
import com.nitesh.CryptoTreading.service.CoinService;
import com.nitesh.CryptoTreading.service.OrderService;
import com.nitesh.CryptoTreading.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;
    @Autowired
    private CoinService coinService;
    @Autowired
    private UserService userService;

    @PostMapping("/pay")
    public ResponseEntity<Order> payOrderPayment(
            @RequestHeader("Authentication") String jwt,
                @RequestBody CreateOrderRequest req
    ) throws Exception{
        User user=userService.findUserProfileByJwt(jwt);
        Coin coin=coinService.findById(req.getCoinId());

        Order order=orderService.processOrder(coin,req.getQuantity(),req.getOrderType(),user);
        return ResponseEntity.ok(order);
    }
    @GetMapping("/{orderId}")
    public ResponseEntity<Order> getOrderById(
            @RequestHeader("Authentication") String jwt,
            @PathVariable Long orderId
    )throws Exception{
        if(jwt==null){
            throw new Exception("Token missing...");
        }
        User user=userService.findUserProfileByJwt(jwt);
        Order order=orderService.getOrderById(orderId);
        if(order.getUser().getId().equals(user.getId())){
            return ResponseEntity.ok(order);
        } else{
            throw new Exception("You don't have access");
        }
    }
    @GetMapping
    public ResponseEntity<List<Order>> getAllOrdersForUser(
            @RequestHeader("Authentication") String jwt,
            @RequestParam(required = false) OrderType order_type,
            @RequestParam(required = false) String asset_symbol
    ) throws  Exception{
        Long userId=userService.findUserProfileByJwt(jwt).getId();
        List<Order> userOrders=orderService.getAllOrdersOfUser(userId,order_type,asset_symbol);
        return  ResponseEntity.ok(userOrders);

    }


}
