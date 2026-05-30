package ru.itmentor.spring.boot_security.demo.hiber.service;

import ru.itmentor.spring.boot_security.demo.hiber.model.Role;
import ru.itmentor.spring.boot_security.demo.hiber.model.User;

import java.util.List;

public interface UserService {
    void addUser(User user);
    User getUserById(Long id);
    void updateUser(User user);
    void deleteUserById(Long id);
    List<User> listUsers();
    User findByEmail(String email);
    List<Role> getAllRoles();
}
