package jp.co.sss.cytech.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import jp.co.sss.cytech.form.ReviewForm;
import jp.co.sss.cytech.mapper.ReviewMapper;
import jp.co.sss.cytech.mapper.UserMapper;
import jp.co.sss.cytech.model.Review;
import jp.co.sss.cytech.model.User;

@Service
public class ReviewService {

    @Autowired
    private ReviewMapper reviewMapper;

    @Autowired
    private UserMapper userMapper;

    public List<Review> findByProductId(Integer productId) {
        return reviewMapper.findByProductId(productId);
    }

    public void save(ReviewForm form, Authentication auth) {
        User user = userMapper.findByEmail(auth.getName());
        Review review = new Review();
        review.setUserId(user.getId());
        review.setProductId(form.getProductId());
        review.setRating(form.getRating());
        review.setComment(form.getComment());
        review.setUserName(form.getUserName());
        reviewMapper.insert(review);
    }
}