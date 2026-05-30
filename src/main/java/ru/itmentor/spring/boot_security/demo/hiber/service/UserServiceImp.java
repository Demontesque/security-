package ru.itmentor.spring.boot_security.demo.hiber.service;

import ru.itmentor.spring.boot_security.demo.hiber.dao.UserDao;
import ru.itmentor.spring.boot_security.demo.hiber.model.Role;
import ru.itmentor.spring.boot_security.demo.hiber.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.List;
@Service
public class UserServiceImp implements UserService {
    @Autowired
    private UserDao userDao;
    @Autowired
    private ru.itmentor.spring.boot_security.demo.hiber.dao.RoleDao roleDao;

    @Override
    @Transactional
    public void addUser(User user) {
        userDao.addUser(user);
    }

    @Override
    @Transactional
    public User getUserById(Long id) {
        return userDao.getUserById(id);
    }

    @Override
    @Transactional
    public void updateUser(User user) {
userDao.updateUser(user);
    }

    @Override
    @Transactional
    public void deleteUserById(Long id) {
userDao.deleteUserById(id);
    }

    @Override
    @Transactional
    public List<User> listUsers() {
        return userDao.listUsers();
    }

    @Override
    public User findByEmail(String email) {
        return userDao.findByEmail(email);
    }

    @Override
    public List<Role> getAllRoles() {
        return roleDao.getAllRoles();
    }
}
