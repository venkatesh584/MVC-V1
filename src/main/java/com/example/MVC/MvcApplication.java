package com.example.MVC;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mvc.controller.ControllerMVC;

@SpringBootApplication
@RestController
public class MvcApplication {

	public static void main(String[] args) {
		SpringApplication.run(MvcApplication.class, args);
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(ConfigMVC.class);
//		ControllerMVC obj =context.getBean("getMvcObject",ControllerMVC.class);
//		obj.getHome();
	}
	@GetMapping
	public String getreq() {
		return "HomePage.jsp";
	}

}
