package repository;

import entity.Restaurant;

import java.util.HashMap;
import java.util.Map;

public class RestaurantRepository {
    Map<String, Restaurant> restuarants = new HashMap<>();
    Map<String, String> nameToid = new HashMap<>();

    public String save(Restaurant r) {
        restuarants.put(r.getRestaurantId(), r);
        nameToid.put(r.getRestaurantName(), r.getRestaurantId());

        return r.getRestaurantId();
    }

    public Restaurant getByName(String name) {
        String id = nameToid.get(name);
        return id == null ? null : restuarants.get(id);
    }

    public boolean existsName(String name) {
        return nameToid.containsKey(name);
    }

}
