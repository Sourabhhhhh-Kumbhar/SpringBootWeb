package com.telusko.SpringBootWeb1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application entry point.
 * @SpringBootApplication enables auto-configuration and component
 * scanning of this package, so @Controller beans such as
 * HomeController are discovered automatically.
 */
@SpringBootApplication
public class SpringBootWeb1Application {

    /**
     * Boots the embedded web server and the Spring context.
     * @param args command-line arguments passed to the application
     */
	public static void main(String[] args)
	{
		SpringApplication.run(SpringBootWeb1Application.class, args);
	}

}
