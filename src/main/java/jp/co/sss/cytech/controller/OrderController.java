package jp.co.sss.cytech.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import jp.co.sss.cytech.form.OrderForm;
import jp.co.sss.cytech.model.CartItem;
import jp.co.sss.cytech.model.Order;
import jp.co.sss.cytech.service.CartService;
import jp.co.sss.cytech.service.OrderService;
import jp.co.sss.cytech.service.ProductService;

@Controller
@RequestMapping("/order")
public class OrderController {

    @Autowired
    private OrderService orderService;

    @Autowired
    private CartService cartService;

    @Autowired
    private ProductService productService;

    @GetMapping("/input")
    public String input(Authentication auth, Model model) {
        List<CartItem> cartItems = cartService.getCartItems(auth);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", cartService.getTotalPrice(cartItems));
        model.addAttribute("orderForm", new OrderForm());
        model.addAttribute("categories", productService.findAllCategories());
        return "order-input";
    }

    @PostMapping("/confirm")
    public String confirm(
            @Valid @ModelAttribute OrderForm orderForm,
            BindingResult result,
            Authentication auth,
            HttpSession session,
            Model model) {

        if (result.hasErrors()) {
            List<CartItem> cartItems = cartService.getCartItems(auth);
            model.addAttribute("cartItems", cartItems);
            model.addAttribute("totalPrice", cartService.getTotalPrice(cartItems));
            model.addAttribute("categories", productService.findAllCategories());
            return "order-input";
        }

        List<CartItem> cartItems = cartService.getCartItems(auth);
        session.setAttribute("orderForm", orderForm);
        model.addAttribute("orderForm", orderForm);
        model.addAttribute("cartItems", cartItems);
        model.addAttribute("totalPrice", cartService.getTotalPrice(cartItems));
        model.addAttribute("categories", productService.findAllCategories());
        return "order-confirm";
    }

    @PostMapping("/complete")
    public String complete(
            Authentication auth,
            HttpSession session,
            Model model) {

        OrderForm orderForm = (OrderForm) session.getAttribute("orderForm");
        Order order = orderService.place(orderForm, auth);
        session.removeAttribute("orderForm");
        model.addAttribute("order", order);
        model.addAttribute("categories", productService.findAllCategories());
        return "order-complete";
    }
}