package com.example.DataJPA2.service;

import org.springframework.stereotype.Service;

import com.example.DataJPA2.model.Vaccine;

public interface IVaccineService {
	public Vaccine registerVaccine(Vaccine vac);
	public Iterable<Vaccine> registerAllVaccine(Iterable<Vaccine> vaccines);
	public Iterable<Vaccine> getAllVaccines();
	public Long getCount();
	public Boolean checkAvailability(Integer id);
	public Vaccine fetchVaccineById(Integer id);
	public String deleteVaccineById(Integer id);
}
