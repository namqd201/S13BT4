package ra.entity;

import java.util.Scanner;

public class Order {
    private String orderId;
    private String customerName;

    public Order() {
    }

    public Order(String orderId, String customerName) {
        this.orderId = orderId;
        this.customerName = customerName;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    // Nhập dữ liệu đơn hàng
    public void inputData(Scanner scanner) {
        // Nhập mã đơn hàng
        while (true) {
            System.out.print("Nhập mã đơn hàng: ");
            orderId = scanner.nextLine().trim();
            if (!orderId.isEmpty()) break;
            System.out.println("Mã đơn hàng không được để trống!");
        }

        // Nhập tên khách hàng
        while (true) {
            System.out.print("Nhập tên khách hàng: ");
            customerName = scanner.nextLine().trim();
            if (!customerName.isEmpty()) break;
            System.out.println("Tên khách hàng không được để trống!");
        }
    }

    @Override
    public String toString() {
        return "Mã đơn hàng: " + orderId + ", Tên khách hàng: " + customerName;
    }
}
