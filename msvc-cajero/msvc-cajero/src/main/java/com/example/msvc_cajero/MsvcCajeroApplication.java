package com.example.msvc_cajero;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class MsvcCajeroApplication {

	public static void main(String[] args) {
		SpringApplication.run(MsvcCajeroApplication.class, args);
	}

}
