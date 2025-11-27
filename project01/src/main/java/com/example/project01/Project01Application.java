package com.example.project01;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.project01.model.Alien;

@SpringBootApplication
public class Project01Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(Project01Application.class, args);
		
		Alien paras = context.getBean(Alien.class);
		paras.setAge(12);
		paras.build();
		
		Alien ram = context.getBean(Alien.class);
		ram.setAge(20);
		ram.build();
	}

}
