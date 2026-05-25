package jp.co.sss.cytech.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import jp.co.sss.cytech.model.CartItem;
import jp.co.sss.cytech.service.CartService;
import jp.co.sss.cytech.service.ProductService;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @PostMapping("/cart/add")
    public String add(
            @RequestParam Integer productId,
            Authentication auth) {
        cartService.addToCart(productId, auth);
        return "redirect:/cart/add?productId=" + productId;
    }

    @GetMapping("/cart/add")
    public String addConfirm(
            @RequestParam Integer productId,
            Authentication auth,
            Model model) {
        List<CartItem> cartItems = cartService.getCartItems(auth);
        int totalPrice = cartService.getTotalPrice(cartItems);
        model.addAttribute("product", productService.findById(productId));
        model.addAttribute("totalPrice", totalPrice);
        model.addAttribute("categories", productService.findAllCategories());
        return "cart-add";
    }

    @GetMapping("/cart")
    public String cartDetail(Authentication auth, Model model) {
        List<CartItem> items = cartService.getCartItems(auth);
        model.addAttribute("cartItems", items);
        model.addAttribute("totalPrice", cartService.getTotalPrice(items));
        model.addAttribute("categories", productService.findAllCategories());
        return "cart-detail";
    }

    @PostMapping("/cart/update")
    public String update(
            @RequestParam Integer cartItemId,
            @RequestParam Integer quantity) {
        cartService.updateQuantity(cartItemId, quantity);
        return "redirect:/cart";
    }

    @PostMapping("/cart/delete")
    public String delete(@RequestParam Integer cartItemId) {
        cartService.deleteItem(cartItemId);
        return "redirect:/cart";
    }
}