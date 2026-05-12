package mth.controller;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import mth.models.Menus;
import mth.models.Roles;
import mth.services.RolesService;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/roleservice")
public class RolesController {

    @Autowired
    RolesService RS;

    @PostMapping("/addrole")
    public Object addRole(@RequestBody Roles r) {
        return RS.addRole(r);
    }

    @DeleteMapping("/deleterole")
    public Object deleteRole(@RequestParam Long role) {
        return RS.deleteRole(role);
    }

    @PostMapping("/addmenu")
    public Object addMenu(@RequestBody Menus m) {
        return RS.addMenu(m);
    }

    @DeleteMapping("/deletemenu")
    public Object deleteMenu(@RequestParam Long mid) {
        return RS.deleteMenu(mid);
    }

    @GetMapping("/roles")
    public Object getAllRoles() {
        return RS.getAllRoles();
    }

    @GetMapping("/menus")
    public Object getAllMenus() {
        return RS.getAllMenus();
    }

    @GetMapping("/mapping")
    public Object getMappedMenus(@RequestParam Long role) {
        return RS.getMappedMenus(role);
    }

    @PostMapping("/savemapping")
    public Object saveMapping(@RequestBody Map<String, Object> body) {
        Long role = Long.valueOf(body.get("role").toString());
        @SuppressWarnings("unchecked")
        List<Long> mids = ((List<Object>) body.get("mids"))
                .stream()
                .map(m -> Long.valueOf(m.toString()))
                .collect(Collectors.toList());
        return RS.saveMapping(role, mids);
    }
}
