package ra.business;

import ra.entity.Order;
import ra.manage.Manage;

import java.util.ArrayList;
import java.util.List;

public class OrderManager implements Manage<Order> {

    private List<Order> orders = new ArrayList<>();

    @Override
    public void add(Order item) {
        // Check trùng mã đơn hàng
        for (Order o : orders) {
            if (o.getOrderId().equalsIgnoreCase(item.getOrderId())) {
                System.out.println("Mã đơn hàng đã tồn tại!");
                return;
            }
        }
        orders.add(item);
        System.out.println("Thêm đơn hàng thành công.");
    }

    @Override
    public void update(int index, Order item) {
        if (index < 0 || index >= orders.size()) {
            System.out.println("Vị trí không hợp lệ!");
            return;
        }
        orders.set(index, item);
        System.out.println("Cập nhật đơn hàng thành công.");
    }

    @Override
    public void delete(int index) {
        if (index < 0 || index >= orders.size()) {
            System.out.println("Vị trí không hợp lệ!");
            return;
        }
        orders.remove(index);
        System.out.println("Xóa đơn hàng thành công.");
    }

    @Override
    public void display() {
        if (orders.isEmpty()) {
            System.out.println("Danh sách đơn hàng trống.");
            return;
        }
        System.out.println("Danh sách đơn hàng:");
        for (int i = 0; i < orders.size(); i++) {
            System.out.println(i + ". " + orders.get(i));
        }
    }

    public int size() {
        return orders.size();
    }
}
