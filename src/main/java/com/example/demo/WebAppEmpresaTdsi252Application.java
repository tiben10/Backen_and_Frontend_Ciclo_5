/*package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class WebAppEmpresaTdsi252Application {

	public static void main(String[] args) {
		SpringApplication.run(WebAppEmpresaTdsi252Application.class, args);
	}

}*/
package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;




@SpringBootApplication(
		exclude= {
				org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration.class}
		)
public class WebAppEmpresaTdsi252Application {

	public static void main(String[] args) {
		SpringApplication.run(WebAppEmpresaTdsi252Application.class, args);
	}

}

