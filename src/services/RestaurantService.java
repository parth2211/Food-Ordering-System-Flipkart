package services;

import entity.MenuItem;
import entity.Restaurant;
import repository.RestaurantRepository;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;

public class RestaurantService {
    RestaurantRepository restaurantRepository;
    AtomicLong idGen = new AtomicLong(2000000);

    public RestaurantService(RestaurantRepository restaurantRepository) {
        this.restaurantRepository = restaurantRepository;
    }

    public String register(String name, String gst, String email, String phone) {
        if(restaurantRepository.existsName(name)) throw new IllegalArgumentException(" Name exist");

        String id = String.valueOf(idGen.getAndIncrement());

        restaurantRepository.save(new Restaurant(id, name, gst, email, phone));
        System.out.println("Registered! RestaurantId: " + id);

        return id;
    }

    public List<String> addItems(String name, String item, double price, int qty) {
        Restaurant r = restaurantRepository.getByName(name);

        if(r == null) throw new NoSuchElementException("Restaurant Not Found");
        r.getCatalogue().put(item, new MenuItem(item, price, qty));

        return new ArrayList<>(r.getCatalogue().keySet());
    }

    public MenuItem search(String name, String item) {
        Restaurant r = restaurantRepository.getByName(name);
        if(r == null) throw new NoSuchElementException("Restaurant Not Found");

        MenuItem mi = r.getCatalogue().get(item);

        if(mi == null) throw new NoSuchElementException("Restaurant Not Found");
        return mi;
    }

    public List<MenuItem> getSortedItems(String name) {
        Restaurant r = restaurantRepository.getByName(name);
        if(r == null) throw new NoSuchElementException("Restaurant Not Found");

        List<MenuItem> list = new ArrayList<>(r.getCatalogue().values());
        list.sort(Comparator.comparingDouble(m -> m.getPrice()));

        return list;
    }

    public Restaurant getByName(String name) {
        Restaurant r = restaurantRepository.getByName(name);
        if(r == null) throw new NoSuchElementException("Restaurant Not Found");

        return r;
    }
}
