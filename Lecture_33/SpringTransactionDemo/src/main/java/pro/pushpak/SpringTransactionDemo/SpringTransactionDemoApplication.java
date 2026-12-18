package pro.pushpak.SpringTransactionDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication
public class SpringTransactionDemoApplication {

	public static void main(String[] args) {

		SpringApplication.run(SpringTransactionDemoApplication.class, args);
		System.out.println("hello");
	}

}
