package pro.pushpak.JPaRelationships;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class JPaRelationshipsApplication {

	public static void main(String[] args) {

		SpringApplication.run(JPaRelationshipsApplication.class, args);
		System.out.println("hello");
	}

}
