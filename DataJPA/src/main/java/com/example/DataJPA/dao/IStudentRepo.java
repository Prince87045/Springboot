package com.example.DataJPA.dao;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.DataJPA.model.Student;

@Repository
public interface IStudentRepo extends CrudRepository<Student, Integer> {

}
