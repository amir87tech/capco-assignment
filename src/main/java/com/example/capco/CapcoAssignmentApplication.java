package com.example.capco;

import com.example.capco.service.CartService;
import com.example.capco.service.SimpleCartService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@Slf4j
public class CapcoAssignmentApplication {

	public static void main(String[] args) {
		SpringApplication.run(CapcoAssignmentApplication.class, args);
	}

}
