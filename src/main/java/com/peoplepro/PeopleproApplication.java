package com.peoplepro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"io.kals", "com.peoplepro"})
public class PeopleproApplication {

	public static void main(String[] args) {
		SpringApplication.run(PeopleproApplication.class, args);
	}

}
