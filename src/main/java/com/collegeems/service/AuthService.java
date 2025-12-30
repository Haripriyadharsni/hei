package com.collegeems.service;

import com.collegeems.dao.UserDAO;
import com.collegeems.model.User;
import com.collegeems.util.Constants;

public class AuthService {
    private UserDAO userDAO = new UserDAO();
    private static AuthService instance;
    private User currentUser;

    private AuthService() {}

    public static AuthService getInstance() {
        if (instance == null) {
            instance = new AuthService();
        }
        return instance;
    }

    public boolean register(User user) {
        // Validate input
        if (user.getUsername() == null || user.getUsername().isEmpty() ||
            user.getEmail() == null || user.getEmail().isEmpty()) {
            return false;
        }

        // Check if user already exists
        if (userDAO.userExists(user.getUsername())) {
            return false;
        }

        return userDAO.registerUser(user);
    }

    public boolean login(String username, String password) {
        User user = userDAO.login(username, password);
        if (user != null) {
            currentUser = user;
            return true;
        }
        return false;
    }

    public void logout() {
        currentUser = null;
    }

    public User getCurrentUser() {
        return currentUser;
    }

    public boolean isLoggedIn() {
        return currentUser != null;
    }

    public boolean isAdmin() {
        return currentUser != null && Constants.ROLE_ADMIN.equals(currentUser.getRole());
    }

    public boolean isStudent() {
        return currentUser != null && Constants.ROLE_STUDENT.equals(currentUser.getRole());
    }

    public boolean isOrganizer() {
        return currentUser != null && Constants.ROLE_ORGANIZER.equals(currentUser.getRole());
    }

    public User getUserById(int userId) {
        return userDAO.getUserById(userId);
    }

    public boolean updateUser(User user) {
        if (userDAO.updateUser(user)) {
            if (currentUser != null && currentUser.getUserId() == user.getUserId()) {
                currentUser = user;
            }
            return true;
        }
        return false;
    }

    public boolean deactivateUser(int userId) {
        return userDAO.deactivateUser(userId);
    }
}
