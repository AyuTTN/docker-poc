package org.ayush.jpain28minutes.controller;


import org.ayush.jpain28minutes.entity.User;
import org.ayush.jpain28minutes.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private
    UserService service;

    @PostMapping
    public User create(@RequestBody User user) {
        System.out.println(user);
        return service.save(user);
    }

    @GetMapping
    public List<User> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
     //   System.out.println("__________________________________________________________________________________________________");
         User byId1 = service.getById(id);
//        final User byId2 = service.getById(id);
//        System.out.println(byId1==byId2);
        return byId1;
    }

    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        User existing = service.getById(id);
        if (existing != null) {
            existing.setName(user.getName());
            existing.setEmail(user.getEmail());
            return service.save(existing);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteById(id);
    }
}
