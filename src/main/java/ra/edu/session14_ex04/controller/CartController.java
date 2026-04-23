package ra.edu.session14_ex04.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.session14_ex04.service.CartService;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService service;

    @GetMapping("/checkout")
    public String checkout(Long userId, Long productId, int quantity) {
        return this.service.checkout(userId, productId, quantity);
    }

    @GetMapping("/pay")
    public String pay(Long orderId) {
        return this.service.payment(orderId);
    }
}