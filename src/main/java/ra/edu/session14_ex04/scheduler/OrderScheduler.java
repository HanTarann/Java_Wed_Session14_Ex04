package ra.edu.session14_ex04.scheduler;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ra.edu.session14_ex04.model.entity.Order;
import ra.edu.session14_ex04.model.entity.Product;

import java.util.List;

@Component
@RequiredArgsConstructor
public class OrderScheduler {
    private final SessionFactory sessionFactory;

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void releaseExpiredOrders() {

        Session session = sessionFactory.getCurrentSession();

        long now = System.currentTimeMillis();
        long timeout = 15 * 60 * 1000;

        List<Order> orders = session.createQuery("from Order where status = 'PENDING'", Order.class).getResultList();

        for (Order order : orders) {
            if (now - order.getCreatedAt() > timeout) {
                Product product = session.find(Product.class, order.getProductId());
                if (product != null) {
                    product.setStock(product.getStock() + order.getQuantity());
                }
                order.setStatus("CANCELLED");
            }
        }
    }
}