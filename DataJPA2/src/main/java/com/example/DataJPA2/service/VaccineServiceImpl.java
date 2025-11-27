package com.example.DataJPA2.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DataJPA2.model.Vaccine;
import com.example.DataJPA2.repo.IVaccineRepo;

@Service
public class VaccineServiceImpl implements IVaccineService {
	
	@Autowired
	public IVaccineRepo repo;
	
	@Override
	public Vaccine registerVaccine(Vaccine vac) {
		return repo.save(vac);
	}

	@Override
	public Iterable<Vaccine> registerAllVaccine(Iterable<Vaccine> vaccines) {
		// TODO Auto-generated method stub
		return repo.saveAll(vaccines);
	}

	@Override
	public Iterable<Vaccine> getAllVaccines() {
		return repo.findAll();
	}

	@Override
	public Long getCount() {
		Long count = repo.count();
		return count;
	}

	@Override
	public Boolean checkAvailability(Integer id) {
		if(repo.existsById(id)) {
			return true;
		}
		return false;
	}

	@Override
	public Vaccine fetchVaccineById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String deleteVaccineById(Integer id) {
		// TODO Auto-generated method stub
		Optional<Vaccine> optional = repo.findById(id);
		if(optional.isPresent()) {
			repo.deleteById(id);
			return "Vaccine with id " + id +" is deleted";
		}
		return "vaccine with id "+ id + " does not exists";
	}

}
