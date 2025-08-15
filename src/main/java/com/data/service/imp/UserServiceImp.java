package com.data.service.imp;

import com.data.model.Customer;
import com.data.repository.CustomerRepository;
import com.data.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImp implements UserService {
    @Autowired
     private CustomerRepository cs;
    @Override
  public Customer login(String userName,String passWord){
        return cs.login(userName,passWord);
    }
}
