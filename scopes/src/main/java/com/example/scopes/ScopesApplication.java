package com.example.scopes;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ScopesApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext context = SpringApplication.run(ScopesApplication.class, args);
		Alien paras = context.getBean(Alien.class);
		paras.build();
		paras.setAge(12);
		System.out.println(paras.getAge());
		
		Alien prince = context.getBean(Alien.class);
		prince.build();
		//prince.setAge(25);
		System.out.println(prince.getAge());	
		System.out.println(paras.getAge());
	}

}
