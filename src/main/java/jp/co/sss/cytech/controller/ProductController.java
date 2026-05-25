package jp.co.sss.cytech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.service.ProductService;
import jp.co.sss.cytech.service.ReviewService;

@Controller
public class ProductController {

    @Autowired
    private ProductService productService;

    @Autowired
    private ReviewService reviewService;

    @GetMapping("/top")
    public String top(Model model) {
        model.addAttribute("saleProducts", productService.findSaleProducts());
        model.addAttribute("categories", productService.findAllCategories());
        return "top";
    }

    @GetMapping("/products")
    public String list(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            Model model) {
        model.addAttribute("products", productService.findAll(keyword, categoryId));
        model.addAttribute("categories", productService.findAllCategories());
        model.addAttribute("keyword", keyword);
        model.addAttribute("categoryId", categoryId);
        return "product-list";
    }

    @GetMapping("/products/{id}")
    public String detail(@PathVariable Integer id, Model model) {
        model.addAttribute("product", productService.findById(id));
        model.addAttribute("reviews", reviewService.findByProductId(id));
        model.addAttribute("categories", productService.findAllCategories());
        return "product-detail";
    }
}