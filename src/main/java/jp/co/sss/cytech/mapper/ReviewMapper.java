package jp.co.sss.cytech.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;

import jp.co.sss.cytech.model.Review;

@Mapper
public interface ReviewMapper {

    List<Review> findByProductId(Integer productId);

    void insert(Review review);
}