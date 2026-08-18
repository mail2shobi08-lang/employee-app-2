package com.wipro.employee;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
@RequestMapping("shobi")
@RestController
@SpringBootApplication
public class EmployeeApp2Application {

	public static void main(String[] args) {
		SpringApplication.run(EmployeeApp2Application.class, args);
	}
	@GetMapping
	public String welcome()
	{
		return "Welcome to Wipro";
	}

}
