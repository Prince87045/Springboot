package com.learning.DataJpaProject2.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.learning.DataJpaProject2.model.Vaccine;
import com.learning.DataJpaProject2.repo.IVaccineRepo;

@Service
public class VaccineService implements IVaccineService {

	@Autowired
	private IVaccineRepo repo;
	
	@Override
	public String registerVaccineInfo(Vaccine vaccine) {
		Vaccine vac = repo.save(vaccine);
		System.out.println("Repo address "+repo);
		System.out.println("Repo implementation class "+repo.getClass().getName());
		Integer id = vac.getId();
		return "Vaccine info stored with id: "+id;
	}

	@Override
	public Iterable<Vaccine> registerMultipleVaccine(Iterable<Vaccine> vaccine) {
		Iterable<Vaccine> vac = repo.saveAll(vaccine);
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
