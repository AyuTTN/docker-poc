package org.ayush.jpain28minutes.service;


import org.ayush.jpain28minutes.entity.User;
import org.ayush.jpain28minutes.repo.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository repo;

    public User save(User user) {
        return repo.save(user);
    }

    public List<User> getAll() {
        return repo.findAll();
    }

    public User getById(Long id) {
        System.out.println("************************************ SERVICE *****************************");
        final User byId1 = repo.findById(id).orElse(null);
        final User byId2 = repo.findById(id).orElse(null);
        System.out.println(byId1==byId2);
       // return repo.findById(id).orElse(null);
        return  byId1;
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

//    public Page<User> findAll() {
//        PageRequest pageRequest = PageRequest.of(0, 2);
//        return repo.findAll(pageRequest);
//    }
}
