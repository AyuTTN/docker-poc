package org.ayush.jpain28minutes.repo;

import org.ayush.jpain28minutes.entity.User;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {

//    List<User> findAll(String email, Pageable pageable);
}
