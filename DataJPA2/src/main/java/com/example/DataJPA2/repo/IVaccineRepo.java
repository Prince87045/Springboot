package com.example.DataJPA2.repo;

import org.springframework.data.repository.CrudRepository;
import com.example.DataJPA2.model.Vaccine;

public interface IVaccineRepo extends CrudRepository<Vaccine, Integer> {
	
}
