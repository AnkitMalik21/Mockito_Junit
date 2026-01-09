package com.pro.mockito.repository;

import com.pro.mockito.model.User;

import java.util.Optional;

public interface UserRepository {
    User save(User user);
    Optional<User> findById(Long id);
    void delete(User user);
    boolean existsByEmail(String email);
}
