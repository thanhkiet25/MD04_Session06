package com.data.repository;

import com.data.model.Customer;

public interface CustomerRepository {
    Customer login(String userName, String passWord);
}
