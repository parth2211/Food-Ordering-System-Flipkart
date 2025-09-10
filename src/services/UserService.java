package services;

import entity.User;
import repository.UserRepository;

import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicLong;

public class UserService {
    UserRepository userRepository;
    AtomicLong idGen = new AtomicLong(1000000);

    public UserService(UserRepository repo) {
        this.userRepository = repo;
    }

    public String register(String name, String email, String phone) {
        if(userRepository.existEmail(email)) {
            throw new IllegalArgumentException("Email already Exist");
        }

        String id = String.valueOf(idGen.getAndIncrement());

        userRepository.save(new User(id, name, email, phone));

        System.out.println("user registered ! UserId: " + id);
        return id;
    }

    public User get(String id) {
        User u = userRepository.get(id);
        if(u == null) throw new NoSuchElementException("User not found");
        return u;
    }
}
