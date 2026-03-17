package GIOI.BAI2;

import BTVN.Kha.Order;
import BTVN.Kha.OrderRepository;

public class DatabaseOrderRepository extends OrderRepository {
    @Override
    public void save(Order order) {
        System.out.println("Lưu đơn hàng vào database: " + order.orderId);
    }
}