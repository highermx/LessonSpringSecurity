package com.iprody.app;

@Entity
public class Address {
    @Id
    @GeneratedValue
    private Long id;
    private String street;
    private String city;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}
