package GIOI.BAI2;

import BTVN.Kha.Order;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        OrderService service1 = new OrderService(new FileOrderRepository(), new EmailService()) {
            @Override
            public void createOrder(Order ord, String mail) {

            }
        };
        Order ord = new Order("ORD001","Nguyễn Văn A", List.of());
        service1.createOrder(ord, "customer@gmail.com");

        Order ord1 = new Order("ORD002","Nguyễn Văn B", List.of());
        OrderService service2 = new OrderService(new DatabaseOrderRepository(), new SMSNotification()) {
            @Override
            public void createOrder(Order ord, String mail) {

            }
        };
        service2.createOrder(ord, "0901234567");
    }
}
