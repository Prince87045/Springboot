package com.learning.DataJpaProject2.repo;

import org.springframework.data.repository.CrudRepository;

import com.learning.DataJpaProject2.model.Vaccine;

public interface IVaccineRepo extends CrudRepository<Vaccine, Integer> {

}
