package com.deloitte.its.repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.deloitte.its.entity.User;

public interface UserRepo extends JpaRepository<User, Integer>{
	Optional<User> findBynameIgnoreCase(String name);
    Optional<User> findByEmailIgnoreCase(String email);
    boolean existsBynameIgnoreCase(String name);
    boolean existsByEmailIgnoreCase(String email);
	

}
