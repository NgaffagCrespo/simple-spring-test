package springunitest.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Profile;
import springunitest.demo.entities.Customer;
import springunitest.demo.repositories.CustomerRepository;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Profile("!test")
	@Bean
	CommandLineRunner commandLineRunner(CustomerRepository customerRepository){
		return args -> {
			customerRepository.save(Customer.builder().firstname("Crespo").lastname("Ngaffag").email("roy@gmail.com")
					.build());
			customerRepository.save(Customer.builder().firstname("Daniela").lastname("Monkam").email("dani@gmail.com")
					.build());
			customerRepository.save(Customer.builder().firstname("Lorince").lastname("Panewe").email("Lori@gmail.com")
					.build());
		};
	}
}
