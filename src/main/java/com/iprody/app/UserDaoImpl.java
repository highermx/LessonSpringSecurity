package com.iprody.app;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class UserDaoImpl implements UserDao {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Override
    public Optional<User> findBasicById(Long id) {
        String sql = "SELECT name, email FROM users WHERE id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) ->
                        new User(rs.getString("name"), rs.getString("email")), id)
                .stream().findFirst();
    }

    @Override
    public Optional<User> findFullById(Long id) {
        return Optional.empty();
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return Optional.empty();
    }
}