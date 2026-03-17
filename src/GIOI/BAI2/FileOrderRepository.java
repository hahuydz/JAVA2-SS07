package GIOI.BAI2;

import BTVN.Kha.Order;

public class FileOrderRepository implements OrderRepository {
    @Override
    public void save(Order order) {
        System.out.println("Lưu đơn hàng vào file: " + order.orderId);
    }
}