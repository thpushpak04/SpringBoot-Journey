package pro.pushpak.SpringDataJpaDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class SpringDataJpaDemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(SpringDataJpaDemoApplication.class, args);
		System.out.println("hello");
	}

}
