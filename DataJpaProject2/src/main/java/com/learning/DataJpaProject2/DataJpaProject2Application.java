package com.learning.DataJpaProject2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.learning.DataJpaProject2.model.Vaccine;
import com.learning.DataJpaProject2.service.VaccineService;

@SpringBootApplication
public class DataJpaProject2Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(DataJpaProject2Application.class, args);
		VaccineService service = container.getBean(VaccineService.class);
		Vaccine vac = new Vaccine("covid",500.43,"china");
		service.registerVaccineInfo(vac);
	}

}
