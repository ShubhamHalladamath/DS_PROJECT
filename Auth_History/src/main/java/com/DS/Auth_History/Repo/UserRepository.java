package com.DS.Auth_History.Repo;

import com.DS.Auth_History.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {


    boolean existsByName(String name);

    Optional<User> findByName(String name);

}
