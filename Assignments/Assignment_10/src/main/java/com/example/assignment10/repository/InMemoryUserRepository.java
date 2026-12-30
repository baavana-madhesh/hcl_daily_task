package com.example.assignment10.repository;

import com.example.assignment10.model.User;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private final ConcurrentMap<String, User> users = new ConcurrentHashMap<>();
    @Override public User save(User user) { users.put(user.email().toLowerCase(), user); return user; }
    @Override public Optional<User> findByEmail(String email) { return Optional.ofNullable(users.get(email.toLowerCase())); }
    @Override public List<User> findAll() { return List.copyOf(users.values()); }
}
