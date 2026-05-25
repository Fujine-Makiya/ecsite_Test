package jp.co.sss.cytech.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jakarta.validation.Valid;
import jp.co.sss.cytech.form.ReviewForm;
import jp.co.sss.cytech.service.ProductService;
import jp.co.sss.cytech.service.ReviewService;

@Controller
@RequestMapping("/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    @Autowired
    private ProductService productService;

    @GetMapping("/new")
    public String newForm(
            @RequestParam Integer productId,
            Model model) {
        ReviewForm form = new ReviewForm();
        form.setProductId(productId);
        model.addAttribute("reviewForm", form);
        model.addAttribute("product", productService.findById(productId));
        model.addAttribute("categories", productService.findAllCategories());
        return "review";
    }

    @PostMapping("/new")
    public String create(
            @Valid @ModelAttribute ReviewForm reviewForm,
            BindingResult result,
            Authentication auth,
            Model model) {

        if (result.hasErrors()) {
            model.addAttribute("product", productService.findById(reviewForm.getProductId()));
            model.addAttribute("categories", productService.findAllCategories());
            return "review";
        }

        reviewService.save(reviewForm, auth);
        return "redirect:/products";
    }
}