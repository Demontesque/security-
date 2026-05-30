package ru.itmentor.spring.boot_security.demo.hiber.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ru.itmentor.spring.boot_security.demo.hiber.dao.RoleDao;
import ru.itmentor.spring.boot_security.demo.hiber.model.Role;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleDao roleDao;

    @Autowired
    public RoleServiceImpl(RoleDao roleDao) {
        this.roleDao = roleDao;
    }

    @Override
    public List<Role> getAllRoles() {
        return roleDao.getAllRoles();
    }

    @Override
    public Role findByName(String name) {
        return roleDao.findByName(name);
    }

    @Override
    public Set<Role> getRolesByIds(List<Long> ids) {
        Set<Role> roles = new HashSet<>();
        for (Long id : ids) {
            Role role = roleDao.getRoleById(id);  // ← нужен метод в RoleDao
            if (role != null) {
                roles.add(role);
            }
        }
        return roles;
    }
}