package com.sandes.soundfy;

import com.sandes.soundfy.controller.CliController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SoundfyApplication implements CommandLineRunner {

	@Autowired
	private CliController cliController;

	public static void main(String[] args) {
		SpringApplication.run(SoundfyApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		cliController.iniciarAplicacao();
	}
}
