package com.bookverse.user_service.repositories;

import com.bookverse.user_service.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
// Bu basit arayüz, CRUD operasyonlarının (Create, Read, Update, Delete)
// çoğunu otomatik olarak miras alır.
public interface UserRepository extends JpaRepository<User, Integer> {
    
}