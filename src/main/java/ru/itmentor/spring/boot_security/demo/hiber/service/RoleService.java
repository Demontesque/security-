package ru.itmentor.spring.boot_security.demo.hiber.service;

import ru.itmentor.spring.boot_security.demo.hiber.model.Role;
import java.util.List;
import java.util.Set;

public interface RoleService {
    List<Role> getAllRoles();
    Role findByName(String name);
    Set<Role> getRolesByIds(List<Long> ids);
}