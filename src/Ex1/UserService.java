package Ex1;

import Ex1.User;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class UserService {

    public Optional<User> getUserById(int id) {

        List<User> users = Arrays.asList(
                new User(1, "Rahul"),
                new User(2, "Priya"),
                new User(3, "Amit")
        );

        for (User user : users) {

            if (user.getId() == id) {
                return Optional.of(user);
            }
        }

        return Optional.empty();  // User not found
    }
}