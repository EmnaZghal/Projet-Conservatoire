package com.instrumentService.instrument;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class InstrumentApplication {

	public static void main(String[] args) {
		SpringApplication.run(InstrumentApplication.class, args);
	}

}
