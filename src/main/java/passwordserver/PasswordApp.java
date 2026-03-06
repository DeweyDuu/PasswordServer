package passwordserver;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
@SpringBootApplication
@ComponentScan(basePackages = {"passwordserver", "service"})
public class PasswordApp {
	public static void main(String[] args) {

        SpringApplication.run(PasswordApp.class, args);
    }
}