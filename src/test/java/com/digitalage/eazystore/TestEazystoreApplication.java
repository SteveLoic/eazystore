package com.digitalage.eazystore;

import org.springframework.boot.SpringApplication;

public class TestEazystoreApplication {

	public static void main(String[] args) {
		SpringApplication.from(EazystoreApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
