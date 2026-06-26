package com.abhi.paytm.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "users_table")
@Data
public class User {
    private String firstName;

    private String lastName;

    private String email;

    private String password;
}
