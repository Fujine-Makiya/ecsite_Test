package jp.co.sss.cytech.mapper;

import org.apache.ibatis.annotations.Mapper;

import jp.co.sss.cytech.model.Order;
import jp.co.sss.cytech.model.OrderItem;

@Mapper
public interface OrderMapper {

    void insertOrder(Order order);

    void insertOrderItem(OrderItem orderItem);
}