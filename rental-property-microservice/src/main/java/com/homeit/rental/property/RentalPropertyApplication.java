package com.homeit.rental.property;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure
		.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

import java.util.Map;

@SpringBootApplication
@EnableDiscoveryClient
public class RentalPropertyApplication {
public static void main(String[] args) {
	SpringApplication app =
		new SpringApplication(RentalPropertyApplication.class);

	virtualThreads(app);
	databaseProperties(app);

	app.run(args);
}

	private static void virtualThreads(SpringApplication app) {
		app.setDefaultProperties(
			Map.of("spring.threads.virtual.enabled", "true"));
	}

	private static void databaseProperties(SpringApplication app) {
		// # H2 Database configuration in PostgreSQL mode
		app.setDefaultProperties(
			Map.of(
					"spring.datasource.url",
					"jdbc:postgresql://localhost:5432/authdb",
					"spring.datasource.driverClassName",
					"org.postgresql.Driver",
					"spring.datasource.username",
					"postgres",
					"spring.datasource.password",
					"2005",
					"spring.jpa.database-platform",
					"org.hibernate.dialect.PostgreSQLDialect",
					"spring.jpa.hibernate.ddl-auto",
					"update",
					"spring.jpa.show-sql",
					"true"
	}
}

