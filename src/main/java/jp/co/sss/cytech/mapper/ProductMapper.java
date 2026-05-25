package jp.co.sss.cytech.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import jp.co.sss.cytech.model.Category;
import jp.co.sss.cytech.model.Product;

@Mapper
public interface ProductMapper {

    List<Product> findAll(
        @Param("keyword") String keyword,
        @Param("categoryId") Integer categoryId
    );

    Product findById(Integer id);

    List<Product> findSaleProducts(Integer month);

    List<Category> findAllCategories();
}