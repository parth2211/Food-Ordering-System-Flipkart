package entity;

import java.util.HashMap;
import java.util.Map;

public class Restaurant {
    private String restaurantId;
    private String restaurantName;
    private String gstNumber;
    private String email;
    private String phone;

    Map<String, MenuItem> catalogue = new HashMap<>();

    public Restaurant(String restaurantId, String restaurantName, String gstNumber, String email, String phone) {
        this.restaurantId = restaurantId;
        this.restaurantName = restaurantName;
        this.gstNumber = gstNumber;
        this.email = email;
        this.phone = phone;
    }

    public String getRestaurantId() {
        return restaurantId;
    }

    public void setRestaurantId(String restaurantId) {
        this.restaurantId = restaurantId;
    }

    public String getRestaurantName() {
        return restaurantName;
    }

    public void setRestaurantName(String restaurantName) {
        this.restaurantName = restaurantName;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Map<String, MenuItem> getCatalogue() {
        return catalogue;
    }

    public void setCatalogue(Map<String, MenuItem> catalogue) {
        this.catalogue = catalogue;
    }
}
