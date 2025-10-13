package vn.hoidanit.laptopshop.service;

import java.util.List;

import org.springframework.stereotype.Service;

import vn.hoidanit.laptopshop.domain.User;
import vn.hoidanit.laptopshop.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> handleGetAllUser() { // lay tat ca user
        List<User> users = this.userRepository.findAll();
        return users;
    }

    public List<User> handleGetUserByEmail(String email) { // lay user theo email
        return this.userRepository.findByEmail(email);
    }

    public User handleSaveUser(User user) { // luu user(truyen vao 1 user)
        User eric = this.userRepository.save(user);
        return eric;
    }

    public User handleShowUserById(long id) {
        return this.userRepository.findById(id);
    }

    public User handleUpdateUser(User user) {
        return this.userRepository.save(user);
    }

    public void handleDeleteUser(long id) {
        this.userRepository.deleteById(id);
    }
}
