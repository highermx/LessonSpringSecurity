package com.iprody.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserDao userDao;

    @Override
    @Transactional(readOnly = true)
    public User getBasicUserById(Long id) {
        return userDao.findBasicById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
    }
}
