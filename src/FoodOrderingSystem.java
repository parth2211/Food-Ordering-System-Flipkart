import entity.MenuItem;
import entity.Order;
import repository.OrderRepository;
import repository.RestaurantRepository;
import repository.UserRepository;
import services.OrderService;
import services.RestaurantService;
import services.UserService;

public class FoodOrderingSystem {
    public static void main(String[] args) {
        UserRepository ur = new UserRepository();
        RestaurantRepository rr = new RestaurantRepository();
        OrderRepository or = new OrderRepository();

        UserService us = new UserService(ur);
        RestaurantService rs = new RestaurantService(rr);
        OrderService os = new OrderService(or, us, rs);

        //Register Restaurant
        rs.register("Donald", "GST123456", "Donald@gmail.com", "123456789");
        rs.addItems("Donald", "Sandwich", 100.00, 4);
        rs.addItems("Donald", "Pizza", 100.00, 2);
        rs.addItems("Donald", "Dosa", 100.00, 8);

        //Register User
        String uid = us.register("Parth", "parth@gmail.com", "12345784");

        //Search Item
        MenuItem mi = rs.search("Donald", "Sandwich");
        System.out.printf("%s, %.2f, %d\n", mi.getItemName(), mi.getPrice(), mi.getQuantity());

        //Place Order
        String o1 = os.placeOrder(uid, "Donald", "Sandwich", 2);
        String o2 = os.placeOrder(uid, "Donald", "Pizza", 2);

        //Get Order
        for(Order o : os.getOrder(uid)) {
            System.out.printf("%s, %s, %d, %s\n", o.getOrderId(), o.getItemName(), o.getQuantity(), o.getStatus());
        }

        //Cancel Order
        os.cancelOrder(o2);
    }
}