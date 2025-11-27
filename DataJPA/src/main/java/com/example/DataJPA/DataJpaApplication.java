package com.example.DataJPA;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.DataJPA.dao.IStudentRepo;
import com.example.DataJPA.model.Student;

@SpringBootApplication
public class DataJpaApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(DataJpaApplication.class, args);
		IStudentRepo repo = container.getBean(IStudentRepo.class);
		System.out.println("Repo implementing class "+ repo.getClass().getName());
		
		Student s1= new Student();
		s1.setId(1);
		s1.setName("Prince");
		s1.setCity("Faridabad");
		repo.save(s1);
		System.out.println("Data saved successfully");
	}

}
