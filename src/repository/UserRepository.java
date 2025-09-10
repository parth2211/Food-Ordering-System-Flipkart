package repository;

import entity.User;

import java.util.HashMap;
import java.util.Map;

public class UserRepository {
    Map<String, User> users = new HashMap<>();
    Map<String, String> emailToId = new HashMap<>();

    public String save(User u) {
        users.put(u.getUserId(), u);
        emailToId.put(u.getEmail(), u.getUserId());

        return u.getUserId();
    }

    public User get(String id) {
        return users.get(id);
    }

    public boolean existEmail(String email) {
        return emailToId.containsKey(email);
    }
}
