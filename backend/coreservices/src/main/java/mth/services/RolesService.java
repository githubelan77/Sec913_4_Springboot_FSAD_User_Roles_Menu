package mth.services;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import mth.models.Menus;
import mth.models.Roles;
import mth.models.Rolesmapping;
import mth.repository.MenusRepository;
import mth.repository.RolesRepository;
import mth.repository.RolesmappingRepository;

@Service
public class RolesService {

    @Autowired
    RolesRepository rolesRepo;

    @Autowired
    MenusRepository menusRepo;

    @Autowired
    RolesmappingRepository mappingRepo;

    public Object addRole(Roles r) {
        Map<String, Object> res = new HashMap<>();
        try {
            rolesRepo.save(r);
            res.put("code", 200);
            res.put("message", "Role added successfully.");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }

    @Transactional
    public Object deleteRole(Long role) {
        Map<String, Object> res = new HashMap<>();
        try {
            mappingRepo.deleteByRole(role);   // clean up mappings first
            rolesRepo.deleteById(role);
            res.put("code", 200);
            res.put("message", "Role deleted successfully.");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }

    public Object addMenu(Menus m) {
        Map<String, Object> res = new HashMap<>();
        try {
            menusRepo.save(m);
            res.put("code", 200);
            res.put("message", "Menu added successfully.");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }

    @Transactional
    public Object deleteMenu(Long mid) {
        Map<String, Object> res = new HashMap<>();
        try {
            mappingRepo.deleteByMid(mid);    // clean up mappings first
            menusRepo.deleteById(mid);
            res.put("code", 200);
            res.put("message", "Menu deleted successfully.");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }

    public Object getAllRoles() {
        Map<String, Object> res = new HashMap<>();
        try {
            List<Roles> list = rolesRepo.findAll();
            res.put("code", 200);
            res.put("roles", list);
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }

    public Object getAllMenus() {
        Map<String, Object> res = new HashMap<>();
        try {
            List<Menus> list = menusRepo.findAll();
            res.put("code", 200);
            res.put("menus", list);
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }

    public Object getMappedMenus(Long role) {
        Map<String, Object> res = new HashMap<>();
        try {
            List<Long> mids = mappingRepo.findMidsByRole(role);
            res.put("code", 200);
            res.put("mids", mids);
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }

    @Transactional
    public Object saveMapping(Long role, List<Long> mids) {
        Map<String, Object> res = new HashMap<>();
        try {
            mappingRepo.deleteByRole(role);
            for (Long mid : mids) {
                Rolesmapping rm = new Rolesmapping();
                rm.setRole(role);
                rm.setMid(mid);
                mappingRepo.save(rm);
            }
            res.put("code", 200);
            res.put("message", "Mapping saved successfully.");
        } catch (Exception e) {
            res.put("code", 500);
            res.put("message", e.getMessage());
        }
        return res;
    }
}
