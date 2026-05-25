package jp.co.sss.cytech.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jp.co.sss.cytech.model.CartItem;

@Mapper
public interface CartMapper {

    List<CartItem> findByUserId(Integer userId);

    CartItem findByUserIdAndProductId(
        @Param("userId") Integer userId,
        @Param("productId") Integer productId
    );

    void insert(CartItem cartItem);

    void updateQuantity(
        @Param("id") Integer id,
        @Param("quantity") Integer quantity
    );

    void deleteById(Integer id);

    void deleteByUserId(Integer userId);
}