package com.learning.DataJpaProject2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="VaccineInfo")
public class Vaccine {
	
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Integer id;
	private String VaccineName;
	private Double VaccineCost;
	private String VaccineCompany;
	
	public Integer getId() {
		return id;
	}
	public String getVaccineName() {
		return VaccineName;
	}
	public void setVaccineName(String vaccineName) {
		VaccineName = vaccineName;
	}
	public Double getVaccineCost() {
		return VaccineCost;
	}
	public void setVaccineCost(Double vaccineCost) {
		VaccineCost = vaccineCost;
	}
	public String getVaccineCompany() {
		return VaccineCompany;
	}
	public void setVaccineCompany(String vaccineCompany) {
		VaccineCompany = vaccineCompany;
	}
	public Vaccine(String vaccineName, Double vaccineCost, String vaccineCompany) {
		super();
		VaccineName = vaccineName;
		VaccineCost = vaccineCost;
		VaccineCompany = vaccineCompany;
	}
	public Vaccine() {
		super();
		// TODO Auto-generated constructor stub
	}
	@Override
	public String toString() {
		return "Vaccine [id=" + id + ", VaccineName=" + VaccineName + ", VaccineCost=" + VaccineCost
				+ ", VaccineCompany=" + VaccineCompany + "]";
	}
	
	
}
