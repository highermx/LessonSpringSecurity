package com.iprody.app;

import java.lang.ScopedValue;

public interface UserService {
    User getBasicUserById(Long id);
    User getFullUserById(Long id);

    ScopedValue<Object> findByEmail(String mail);

    void createUser(User testUser);
}
