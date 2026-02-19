package com.testitgroup.numberseven;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class NumbersevenApplication {

	public static void main(String[] args) {
		SpringApplication.run(NumbersevenApplication.class, args);
	}

	@Bean
    public CommandLineRunner run(UniversityService universityService) {
        return args -> {
            universityService.fetchAndSaveAsCsv();
        };
    }

}
