package pro.pushpak.HibernateDemoPractice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class HibernateDemoPracticeApplication {

	public static void main(String[] args) {

		SpringApplication.run(HibernateDemoPracticeApplication.class, args);

		System.out.println("hello");
	}

}
