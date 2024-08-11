package com.deutsche.deutsche;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DeutscheApplication implements CommandLineRunner {

	@Autowired
	// Global - but not static for main ==> thus CommandLineRunner
	DB dB;

	public static void main(String[] args) {
		SpringApplication.run(DeutscheApplication.class, args);
	}



	@Override
	public void run(String... args) throws Exception {

		// Tightly Coupled
		//dB = new ProdDB();
		System.out.println(dB.getData());
	}


}
