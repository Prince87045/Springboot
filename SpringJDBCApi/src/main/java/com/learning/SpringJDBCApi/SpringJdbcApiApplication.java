package com.learning.SpringJDBCApi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.learning.SpringJDBCApi.dao.ImplementerDaoImpl;

@SpringBootApplication
public class SpringJdbcApiApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(SpringJdbcApiApplication.class, args);
		ImplementerDaoImpl dao = container.getBean(ImplementerDaoImpl.class);
		dao.getImplementersInfo().forEach(i->System.out.println(i));		
		
	}

}
