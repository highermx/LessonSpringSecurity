package com.iprody.app;

import java.util.Set;

@Entity
public class Authority {
    @Id
    private String role;

    @ManyToMany(mappedBy = "authorities")
    private Set<User> users;
}