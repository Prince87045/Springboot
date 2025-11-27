package com.example.scopes;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.example.scopes.resources.Laptop;

@Component
@Scope("singleton")
public class Alien {
	private int age;
	
	@Autowired
	private Laptop laptop;
	public Alien() {
		System.out.println("Alien object created");
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void build() {
		laptop.compile();
		System.out.println("building awesome apps");
	}

}
