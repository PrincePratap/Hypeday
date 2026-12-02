package com.Hypeday;

import org.springframework.boot.SpringApplication;

public class TestHypedayApplication {

	public static void main(String[] args) {
		SpringApplication.from(HypedayApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
