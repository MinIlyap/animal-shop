package ru.rsreu.animalshop.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "shop_users")
@NoArgsConstructor
@Getter
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, unique = true)
    @Setter
    private String email;

    @Column(nullable = false)
    @Setter
    private String password;

    @Column(nullable = false)
    @Setter
    private String username;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    @Setter
    private Gender gender;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    @Setter
    private Role role = Role.USER;

    public User(String email, String username, Gender gender) {
        this.email = email;
        this.username = username;
        this.gender = gender;
    }

    @OneToMany(mappedBy = "user")
    private List<Order> orders;
}
