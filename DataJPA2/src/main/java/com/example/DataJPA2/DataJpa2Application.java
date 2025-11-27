package com.example.DataJPA2;

import java.util.ArrayList;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.example.DataJPA2.model.Vaccine;
import com.example.DataJPA2.service.IVaccineService;

@SpringBootApplication
public class DataJpa2Application {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = SpringApplication.run(DataJpa2Application.class, args);
		IVaccineService service = container.getBean(IVaccineService.class);
		
		Vaccine v1=new Vaccine();
		v1.setVaccineName("covishield");
		v1.setVaccineCompany("Russian");
		v1.setVaccineCost(5000.43);
		
		Vaccine v2=new Vaccine();
		v2.setVaccineName("covaxin");
		v2.setVaccineCompany("Indian");
		v2.setVaccineCost(2000.43);
		
		Vaccine v3=new Vaccine();
		v3.setVaccineName("sputnik");
		v3.setVaccineCompany("American");
		v3.setVaccineCost(6000.43);
		
		/*ArrayList<Vaccine> vaccines = new ArrayList<>();
		vaccines.add(v1);
		vaccines.add(v2);
		vaccines.add(v3); */
		
		//service.registerVaccine(v1);
		//service.registerAllVaccine(vaccines);
		service.getAllVaccines().forEach(v->System.out.println(v));
		System.out.println(service.getCount());
		System.out.println(service.checkAvailability(52));
		System.out.println(service.deleteVaccineById(152));
	}

}
