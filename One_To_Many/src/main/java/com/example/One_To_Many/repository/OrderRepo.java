package com.example.One_To_Many.repository;

import com.example.One_To_Many.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order,Long> {
}
