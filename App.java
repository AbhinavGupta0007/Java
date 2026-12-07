
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

// User class
class User {

    private String username;
    private String email;

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Username: " + username + ", Email: " + email;
    }
}

// UserService class
class UserService {

    private List<User> users;

    public UserService(List<User> users) {
        this.users = users;
    }

    public Optional<User> findUser(String username) {

        return users.stream()
                .filter(user -> user.getUsername().equalsIgnoreCase(username))
                .findFirst();
    }
}

// Main class
public class App {

    public static void main(String[] args) {

        List<User> users = Arrays.asList(
                new User("Abhinav", "abhinav@gmail.com"),
                new User("Rahul", "rahul@gmail.com"),
                new User("Aman", "aman@gmail.com")
        );

        UserService userService = new UserService(users);

        String searchUsername = "Abhinav";

        Optional<User> result = userService.findUser(searchUsername);

        if (result.isPresent()) {

            System.out.println("User found!");
            System.out.println(result.get());

        } else {

            System.out.println("Error: User not found!");
        }
    }
}
