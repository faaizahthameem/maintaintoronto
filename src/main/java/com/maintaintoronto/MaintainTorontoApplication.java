package com.maintaintoronto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MaintainTorontoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MaintainTorontoApplication.class, args);
		System.out.println("Maintain Toronto Application is up and running!");
	}

}
