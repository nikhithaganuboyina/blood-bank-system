package com.bloodbank.service;

import com.bloodbank.entity.Role;
import java.util.List;

public interface RoleService {
    Role createRole(Role role);
    Role getRoleById(Integer id);
    Role getRoleByName(String name);
    List<Role> getAllRoles();
}
