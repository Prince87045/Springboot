package com.learning.DataJpaProject2.service;

import com.learning.DataJpaProject2.model.Vaccine;

public interface IVaccineService {
	public String registerVaccineInfo(Vaccine vaccine);
	public Iterable<Vaccine> registerMultipleVaccine(Iterable<Vaccine> vaccine);
}
