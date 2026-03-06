/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg2023assm;

/**
 *
 * @author Admin
 */
import java.io.*;
import java.util.ArrayList;         
import java.util.List;

public class UserRegistration {
    private List<User> users;
    private static final String USER_DATA_FILE = "users.txt";

    public UserRegistration() {
        users = new ArrayList<>();
        loadUserData();
    }

    // Register a new user and return true if registration is successful
   public boolean registerUser(String userName, String email, String userId, String password) {
    // Check if the userId already registered
    for (User existingUser : users) {
        if (existingUser.getUserId().equals(userId)) {
            return false;  // User already registered, registration failed
        }
    }
 
    User newUser = new User(userName, email, userId, password);
    users.add(newUser);
    saveUserData();
    return true; // Registration successful
}
    // Authenticate user based on userId and password
    public boolean authenticateUser(String userId, String password) {
        for (User user : users) {
            if (user.getUserId().equals(userId) && user.getPassword().equals(password)) {
                return true; // User is authenticated
            }
        }
        return false; // User not found or password doesn't match
    }
    

    // Save user data to a file
    private void saveUserData() {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(USER_DATA_FILE))) {
            outputStream.writeObject(users);
        } catch (IOException e) {
        }
    }

    // Load user data from a file***
    private void loadUserData() {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(USER_DATA_FILE))) {
            users = (List<User>) inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {

        }
    }
    
    //find the user password
public User findUserById(String email, String userId) {
    for (User user : users) {
        if (user.getUserId().equals(userId) && user.getEmail().equals(email)) {
            return user; // Return the user object that matches both email and userId
        }
    }
    return null; // User not found
}}
