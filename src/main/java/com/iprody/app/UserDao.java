package com.iprody.app;

import java.util.Optional;

public interface UserDao {
    Optional<User> findBasicById(Long id);
    Optional<User> findFullById(Long id);
    Optional<User> findByEmail(String email);
}
