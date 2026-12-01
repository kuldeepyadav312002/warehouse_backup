package com.warehouse.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.warehouse.models.User;

@Repository
public interface UserRepository  extends JpaRepository <User,Long>{




	Optional<User> findByPhone(String phone);

}
