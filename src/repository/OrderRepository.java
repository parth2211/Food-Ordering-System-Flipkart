package repository;

import entity.Order;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OrderRepository {
    Map<String, Order> orders = new HashMap<>();

    public List<Order> listByUser(String userId) {
        List<Order> list = new ArrayList<>();
        for (Order o : orders.values()) {
            if (o.getUserId().equals(userId)) {
                list.add(o);
            }
        }
        return list;
    }

    public Order get(String orderId) {
        return orders.get(orderId);
    }

    public void save(Order o) {
        orders.put(o.getOrderId(), o);
    }
}
