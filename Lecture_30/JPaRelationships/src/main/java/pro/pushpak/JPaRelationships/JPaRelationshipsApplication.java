package pro.pushpak.JPaRelationships;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = DataSourceAutoConfiguration.class)
public class JPaRelationshipsApplication {

	public static void main(String[] args) {

		SpringApplication.run(JPaRelationshipsApplication.class, args);
		System.out.println("hello");
	}

}
