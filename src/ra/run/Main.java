package ra.run;

import ra.business.OrderManager;
import ra.entity.Order;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        OrderManager manager = new OrderManager();

        while (true) {
            System.out.println("********** QUẢN LÝ ĐƠN HÀNG **********");
            System.out.println("1. Thêm đơn hàng");
            System.out.println("2. Sửa đơn hàng");
            System.out.println("3. Xóa đơn hàng");
            System.out.println("4. Hiển thị danh sách đơn hàng");
            System.out.println("5. Thoát");
            System.out.print("Lựa chọn của bạn: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    Order order = new Order();
                    order.inputData(scanner);
                    manager.add(order);
                    break;

                case "2":
                    if (manager.size() == 0) {
                        System.out.println("Danh sách trống, không thể sửa.");
                        break;
                    }
                    manager.display();
                    System.out.print("Nhập vị trí đơn hàng cần sửa: ");
                    int updateIndex = Integer.parseInt(scanner.nextLine());

                    Order newOrder = new Order();
                    newOrder.inputData(scanner);
                    manager.update(updateIndex, newOrder);
                    break;

                case "3":
                    if (manager.size() == 0) {
                        System.out.println("Danh sách trống, không thể xóa.");
                        break;
                    }
                    manager.display();
                    System.out.print("Nhập vị trí đơn hàng cần xóa: ");
                    int deleteIndex = Integer.parseInt(scanner.nextLine());
                    manager.delete(deleteIndex);
                    break;

                case "4":
                    manager.display();
                    break;

                case "5":
                    System.out.println("Thoát chương trình.");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        }
    }
}
