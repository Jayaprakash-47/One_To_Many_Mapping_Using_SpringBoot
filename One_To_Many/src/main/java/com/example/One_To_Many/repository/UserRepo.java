package com.example.One_To_Many.repository;

import com.example.One_To_Many.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Long> {
}
