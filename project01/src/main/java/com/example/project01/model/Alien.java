package com.example.project01.model;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype") //if scope is prototype can create multiple object when request is sent
public class Alien {
	private int age;
	public void build() {
		System.out.println("build new alien with age "+age);
		
	}
	
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public Alien() {
		super();
		System.out.println("alien object created");
		// TODO Auto-generated constructor stub
	}
}
