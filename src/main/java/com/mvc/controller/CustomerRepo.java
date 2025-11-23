package com.mvc.controller;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mvc.model.CustomerModel;

public interface CustomerRepo extends JpaRepository<CustomerModel, Integer>{

}
