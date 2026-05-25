package jp.co.sss.cytech.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import jp.co.sss.cytech.mapper.CartMapper;
import jp.co.sss.cytech.mapper.UserMapper;
import jp.co.sss.cytech.model.CartItem;
import jp.co.sss.cytech.model.User;

@Service
public class CartService {

    @Autowired
    private CartMapper cartMapper;

    @Autowired
    private UserMapper userMapper;

    public Integer getUserId(Authentication auth) {
        User user = userMapper.findByEmail(auth.getName());
        return user.getId();
    }

    public List<CartItem> getCartItems(Authentication auth) {
        return cartMapper.findByUserId(getUserId(auth));
    }

    public int getTotalPrice(List<CartItem> items) {
        return items.stream().mapToInt(CartItem::getSubtotal).sum();
    }

    public void addToCart(Integer productId, Authentication auth) {
        Integer userId = getUserId(auth);
        CartItem existing = cartMapper.findByUserIdAndProductId(userId, productId);
        if (existing != null) {
            cartMapper.updateQuantity(existing.getId(), existing.getQuantity() + 1);
        } else {
            CartItem item = new CartItem();
            item.setUserId(userId);
            item.setProductId(productId);
            item.setQuantity(1);
            cartMapper.insert(item);
        }
    }

    public void updateQuantity(Integer cartItemId, Integer quantity) {
        if (quantity <= 0) {
            cartMapper.deleteById(cartItemId);
        } else {
            cartMapper.updateQuantity(cartItemId, quantity);
        }
    }

    public void deleteItem(Integer cartItemId) {
        cartMapper.deleteById(cartItemId);
    }

    public void clearCart(Authentication auth) {
        cartMapper.deleteByUserId(getUserId(auth));
    }
}