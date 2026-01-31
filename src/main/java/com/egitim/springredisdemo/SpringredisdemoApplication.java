package com.egitim.springredisdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class SpringredisdemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringredisdemoApplication.class, args);
	}

}
