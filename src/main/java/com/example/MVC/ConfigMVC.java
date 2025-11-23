package com.example.MVC;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.mvc.controller.ControllerMVC;
import com.mvc.controller.CustomerRepo;
import com.mvc.model.CustomerModel;

import jakarta.persistence.EntityManager;
@Configuration
public class ConfigMVC {
	@Bean
	public ControllerMVC getMvcObject() {
		return new ControllerMVC();
	}
}
