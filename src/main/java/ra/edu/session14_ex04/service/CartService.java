package ra.edu.session14_ex04.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import ra.edu.session14_ex04.model.entity.Order;
import ra.edu.session14_ex04.model.entity.Product;

@Service
@RequiredArgsConstructor
public class CartService {

    private final SessionFactory sessionFactory;

    @Transactional
    public String checkout(Long userId, Long productId, int quantity) {
        Session session = sessionFactory.getCurrentSession();

        Product product = session.find(Product.class, productId);

        if (product == null) return "Sản phẩm không tồn tại";

        if (product.getStock() < quantity) return "Hết hàng";

        product.setStock(product.getStock() - quantity);

        Order order = Order.builder()
                .userId(userId)
                .productId(productId)
                .quantity(quantity)
                .status("PENDING")
                .createdAt(System.currentTimeMillis())
                .build();

        session.persist(order);

        return "Đã giữ hàng 15 phút";
    }

    @Transactional
    public String payment(Long orderId) {
        Session session = sessionFactory.getCurrentSession();

        Order order = session.find(Order.class, orderId);

        if (order == null) return "Không tìm thấy đơn";

        order.setStatus("COMPLETED");

        return "Thanh toán thành công";
    }
}