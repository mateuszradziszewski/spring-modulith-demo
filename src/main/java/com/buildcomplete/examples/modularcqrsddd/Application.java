package com.buildcomplete.examples.modularcqrsddd;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.modulith.Modulithic;

@SpringBootApplication
@Modulithic(sharedModules = "core")
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

}
