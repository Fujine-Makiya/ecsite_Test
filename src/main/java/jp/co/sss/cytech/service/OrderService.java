package jp.co.sss.cytech.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import jp.co.sss.cytech.form.OrderForm;
import jp.co.sss.cytech.mapper.OrderMapper;
import jp.co.sss.cytech.model.CartItem;
import jp.co.sss.cytech.model.Order;
import jp.co.sss.cytech.model.OrderItem;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private CartService cartService;

    @Transactional
    public Order place(OrderForm form, Authentication auth) {
        List<CartItem> cartItems = cartService.getCartItems(auth);
        int totalPrice = cartService.getTotalPrice(cartItems);
        Integer userId = cartService.getUserId(auth);

        Order order = new Order();
        order.setUserId(userId);
        order.setName(form.getName());
        order.setAddress(form.getAddress());
        order.setApartment(form.getApartment());
        order.setCardNumber(form.getCardNumber());
        order.setCardExpiry(form.getCardExpiry());
        order.setTotalPrice(totalPrice);

        orderMapper.insertOrder(order);

        List<OrderItem> orderItems = new ArrayList<>();
        for (CartItem ci : cartItems) {
            OrderItem oi = new OrderItem();
            oi.setOrderId(order.getId());
            oi.setProductId(ci.getProductId());
            oi.setQuantity(ci.getQuantity());
            oi.setPrice(ci.getTaxIncludedPrice());
            orderItems.add(oi);
            orderMapper.insertOrderItem(oi);
        }

        order.setOrderItems(orderItems);
        cartService.clearCart(auth);
        return order;
    }
}