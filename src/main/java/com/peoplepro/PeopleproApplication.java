package com.peoplepro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan({
        "com.peoplepro",
        "kals.com.core"
})
public class PeopleproApplication {

	public static void main(String[] args) {
		SpringApplication.run(PeopleproApplication.class, args);
	}

}
