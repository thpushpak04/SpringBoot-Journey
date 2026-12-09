package pro.pushpak.RealWorldPerformance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class RealWorldPerformanceApplication {

	public static void main(String[] args) {

		SpringApplication.run(RealWorldPerformanceApplication.class, args);
		System.out.println("hello");
	}

}
