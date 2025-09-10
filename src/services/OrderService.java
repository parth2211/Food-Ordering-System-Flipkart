package services;

import entity.*;
import repository.OrderRepository;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;

public class OrderService {
    OrderRepository orderRepository;
    UserService userService;
    RestaurantService restaurantService;
    AtomicLong idGen = new AtomicLong(3000000);

    public OrderService(OrderRepository orderRepository, UserService userService, RestaurantService restaurantService) {
        this.orderRepository = orderRepository;
        this.userService = userService;
        this.restaurantService = restaurantService;
    }

    public String placeOrder(String userId, String restaurantName, String itemName, int qty) {
        User u = userService.get(userId);

        if(u == null) throw new NoSuchElementException("User not found");

        Restaurant r = restaurantService.getByName(restaurantName);
        MenuItem mi = r.getCatalogue().get(itemName);

        if(mi == null) throw new NoSuchElementException("Item Not Found");

        if(mi.getQuantity() < qty) throw new IllegalArgumentException("Not Enough Quantity");
        mi.setQuantity(mi.getQuantity() - qty);

        String id = String.valueOf(idGen.getAndIncrement());

        Order order = new Order(id, userId, restaurantName, itemName, qty, mi.getPrice() * qty);
        orderRepository.save(order);

        System.out.println("Order pplaced! OrderId: " + id);
        return id;
    }

    public List<Order> getOrder(String uid) {
        User u = userService.get(uid);
        if(u == null) throw new NoSuchElementException("User not found");

        return orderRepository.listByUser(uid);
    }

    public void cancelOrder(String oid) {
        Order o = orderRepository.get(oid);
        if(o == null) throw new NoSuchElementException("Order Not Found");

        if(o.getStatus().equals(OrderStatus.CANCELLED)) throw new NoSuchElementException("Order Already cancelled");
        o.setStatus(OrderStatus.CANCELLED);

        Restaurant r = restaurantService.getByName(o.getRestaurantName());
        MenuItem mi = r.getCatalogue().get(o.getItemName());

        if(mi != null) mi.setQuantity(mi.getQuantity() + o.getQuantity());
        System.out.println("Order: " + oid + " cancelled!");
    }
}
