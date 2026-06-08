import java.util.ArrayList;
import java.util.List;

public class OrderManager implements Manage<Order> {
    private final List<Order> orderList = new ArrayList<>();

    @Override
    public void add(Order order) {
        orderList.add(order);
        System.out.println("Đơn hàng đã được thêm thành công.");
    }

    @Override
    public void update(int index, Order newOrderData) {
        if (index >= 0 && index < orderList.size()) {
            orderList.set(index, newOrderData);
            System.out.println("Đơn hàng đã được sửa thành công.");
        }
    }

    @Override
    public void delete(int index) {
        if (index >= 0 && index < orderList.size()) {
            orderList.remove(index);
            System.out.println("Đơn hàng đã được xóa thành công.");
        }
    }

    @Override
    public void display() {
        if (orderList.isEmpty()) {
            return;
        }
        int count = 1;
        for (Order order : orderList) {
            System.out.println(count + ". " + order);
            count++;
        }
    }

    public int findIndexById(String id) {
        for (int i = 0; i < orderList.size(); i++) {
            if (orderList.get(i).getId().equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    public boolean isEmpty() {
        return orderList.isEmpty();
    }
}