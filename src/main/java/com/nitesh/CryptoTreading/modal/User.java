package com.nitesh.CryptoTreading.modal;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.nitesh.CryptoTreading.domain.USER_ROLE;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Table(name = "users")
@Data
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String username;
    private String email;
    @Column(name = "mobile", unique = true, length = 15)
    private String mobile;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    private USER_ROLE role= USER_ROLE.CUSTOMER;
    @Embedded
    private TwoFactorAuth twoFactorAuth=new TwoFactorAuth();


}
