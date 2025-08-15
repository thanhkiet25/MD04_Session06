package com.data.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Customer {
    private int id;
    private String userName;
    private String phone;
    private String address;
    private String gender;
    private String email;
    private Role role;
    private String passWord;
}

