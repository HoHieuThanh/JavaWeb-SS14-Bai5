package com.ex.ss14bai5.service;

import com.ex.ss14bai5.model.entity.Order;
import com.ex.ss14bai5.model.entity.OrderDetail;
import com.ex.ss14bai5.model.entity.Product;
import com.ex.ss14bai5.model.entity.Wallet;
import com.ex.ss14bai5.util.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentService {

    public void processPayment(List<OrderDetail> details, Long walletId) {

        Session session = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = null;

        try {
            tx = session.beginTransaction();

            Wallet wallet = session.find(Wallet.class, walletId);

            double total = details.stream()
                    .mapToDouble(d -> d.getPrice() * d.getQuantity())
                    .sum();

            if (wallet == null) throw new RuntimeException("Không có ví");

            if (wallet.getBalance() < total) {
                throw new RuntimeException("Không đủ tiền");
            }

            wallet.setBalance(wallet.getBalance() - total);

            Order order = new Order();
            order.setTotalAmount(total);
            order.setStatus("PROCESSING");
            session.persist(order);

            for (OrderDetail d : details) {

                Product p = session.find(Product.class, d.getProductId());

                if (p == null) {
                    throw new RuntimeException("Sản phẩm không tồn tại");
                }

                if (p.getStock() < d.getQuantity()) {
                    throw new RuntimeException("Hết hàng: " + p.getName());
                }

                p.setStock(p.getStock() - d.getQuantity());

                d.setOrderId(order.getId());
                session.persist(d);
            }

            order.setStatus("SUCCESS");

            tx.commit();

            System.out.println("Thanh toán thành công!");

        } catch (Exception e) {

            if (tx != null) tx.rollback();

            System.out.println("Thất bại: " + e.getMessage());
        } finally {
            session.close();
        }
    }
}

