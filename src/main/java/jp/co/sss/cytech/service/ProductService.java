package jp.co.sss.cytech.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import jp.co.sss.cytech.mapper.ProductMapper;
import jp.co.sss.cytech.model.Category;
import jp.co.sss.cytech.model.Product;

@Service
public class ProductService {

    @Autowired
    private ProductMapper productMapper;

    public List<Product> findAll(String keyword, Integer categoryId) {
        return productMapper.findAll(keyword, categoryId);
    }

    public Product findById(Integer id) {
        return productMapper.findById(id);
    }

    public List<Product> findSaleProducts() {
        int month = LocalDate.now().getMonthValue();
        return productMapper.findSaleProducts(month);
    }

    public List<Category> findAllCategories() {
        return productMapper.findAllCategories();
    }
}