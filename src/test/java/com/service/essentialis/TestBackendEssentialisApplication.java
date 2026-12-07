package com.service.essentialis;

import org.springframework.boot.SpringApplication;

public class TestBackendEssentialisApplication {

	public static void main(String[] args) {
		SpringApplication.from(BackendEssentialisApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
