package com.ex.ss14bai5;

import com.ex.ss14bai5.model.entity.OrderDetail;
import com.ex.ss14bai5.model.entity.Product;
import com.ex.ss14bai5.model.entity.Wallet;
import com.ex.ss14bai5.service.PaymentService;
import com.ex.ss14bai5.util.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class Ss14Bai5Application {
    static Scanner sc = new Scanner(System.in);
    static PaymentService service;
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(Ss14Bai5Application.class, args);
        service = context.getBean(PaymentService.class);

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nạp tiền");
            System.out.println("2. Xem sản phẩm");
            System.out.println("3. Thanh toán");
            System.out.println("4. Thoát");

            int choice = safeInt();

            switch (choice) {
                case 1 -> napTien();
                case 2 -> xemSanPham();
                case 3 -> thanhToan();
                case 4 -> System.exit(0);
                default -> System.out.println("Sai lựa chọn!");
            }
        }
    }

    static int safeInt() {
        try {
            return Integer.parseInt(sc.nextLine());
        } catch (Exception e) {
            return -1;
        }
    }

    static void napTien() {
        System.out.print("Nhập số tiền: ");
        double money = Double.parseDouble(sc.nextLine());

        Session s = HibernateUtils.getSessionFactory().openSession();
        Transaction tx = s.beginTransaction();

        Wallet w = s.find(Wallet.class, 1L);
        if (w == null) {
            w = new Wallet();
            w.setBalance(money);
            s.persist(w);
        } else {
            w.setBalance(w.getBalance() + money);
        }

        tx.commit();
        s.close();

        System.out.println("Đã nạp!");
    }

    static void xemSanPham() {
        Session s = HibernateUtils.getSessionFactory().openSession();

        List<Product> list = s.createQuery("FROM Product", Product.class).list();

        list.forEach(p ->
                System.out.println(p.getId() + " - " + p.getName() + " - stock: " + p.getStock())
        );

        s.close();
    }

    static void thanhToan() {
        try {
            List<OrderDetail> list = new ArrayList<>();

            System.out.print("Số sản phẩm: ");
            int n = safeInt();

            for (int i = 0; i < n; i++) {
                OrderDetail d = new OrderDetail();

                System.out.print("Product ID: ");
                d.setProductId(Long.parseLong(sc.nextLine()));

                System.out.print("Số lượng: ");
                d.setQuantity(Integer.parseInt(sc.nextLine()));

                System.out.print("Giá: ");
                d.setPrice(Double.parseDouble(sc.nextLine()));

                list.add(d);
            }

            service.processPayment(list, 1L);

        } catch (Exception e) {
            System.out.println("Lỗi nhập liệu!");
        }
    }

}
