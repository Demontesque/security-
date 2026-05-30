package ru.itmentor.spring.boot_security.demo.hiber.dao;

import ru.itmentor.spring.boot_security.demo.hiber.model.Role;
import java.util.List;

public interface RoleDao {
    List<Role> getAllRoles();
    Role findByName(String name);
    Role getRoleById(Long id);
}