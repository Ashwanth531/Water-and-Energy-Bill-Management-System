package service;

import dao.UserDAO;
import model.User;

public class UserService {
    private UserDAO userDAO;

    public UserService() {
        this.userDAO = new UserDAO();
    }

    public User login(String username, String password) {
        return userDAO.authenticateUser(username, password);
    }

    public int getUserId(String username) {
        return userDAO.getUserId(username);
    }

    public boolean registerUser(User user) {
        return userDAO.addUser(user);
    }
}