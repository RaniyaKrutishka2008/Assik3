package controllers;

import entities.User;
import repositories.interfaces.IURepository;
import java.util.List;

public class UserController {
    private final IURepository repo;

    public UserController(IURepository repo) {
        this.repo = repo;
    }

    public String createUser(String name, String surname, String gender) {
        boolean male = gender.toLowerCase().equals("male");
        User user = new User(name, surname, male);
        boolean created = repo.createUser(user);
        return created ? "User was created!" : "User was not created!";
    }

    public String getUser(int id) {
        User user = repo.getUser(id);
        return (user == null ? "User was not found!" : user.toString());
    }

    public String getAllUsers() {
        List<User> users;
        users = repo.getAllUsers();

        StringBuilder response = new StringBuilder();
        for (User user : users) {
            response.append(user.toString()).append("\n");
        }

        return response.toString();
    }
}
