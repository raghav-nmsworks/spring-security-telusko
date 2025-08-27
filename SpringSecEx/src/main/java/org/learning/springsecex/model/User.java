package org.learning.springsecex.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    private int id;
    @Column(unique = true)
    private String username;
    private String password;
}
