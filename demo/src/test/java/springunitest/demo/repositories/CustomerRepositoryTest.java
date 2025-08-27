package springunitest.demo.repositories;

import org.assertj.core.api.AssertionsForClassTypes;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import springunitest.demo.entities.Customer;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.*;

@ActiveProfiles("test")
@DataJpaTest
class CustomerRepositoryTest {

    @Autowired
    private CustomerRepository customerRepository;

    // This method would insert data in database before executing test
    @BeforeEach
    public void setUp(){
        customerRepository.save(Customer.builder().firstname("Crespo").lastname("Ngaffag").email("roy@gmail.com")
                .build());
        customerRepository.save(Customer.builder().firstname("Daniela").lastname("Monkam").email("dani@gmail.com")
                .build());
        customerRepository.save(Customer.builder().firstname("Lorince").lastname("Panewe").email("Lori@gmail.com")
                .build());
    }

    @Test
    public void shouldFindCustomerByEmail(){
        String theEmail = "roy@gmail.com";
       Optional<Customer> result = customerRepository.findByEmail(theEmail);
       //If the result is present then the test is ok
        assertThat(result).isPresent();
    }

    @Test
    public void shouldFindNotCustomerByEmail(){
        String theEmail = "xrtyh@gmail.com";
        Optional<Customer> result = customerRepository.findByEmail(theEmail);
        //If the result is present then the test is ok
        assertThat(result).isEmpty();
    }

    @Test
    public void shouldFindCustomerByFirsname(){
        String thekeyword = "e";
        List<Customer> expected = List.of(
                Customer.builder().firstname("Crespo").lastname("Ngaffag").email("roy@gmail.com")
                        .build(),
                Customer.builder().firstname("Daniela").lastname("Monkam").email("dani@gmail.com")
                        .build(),
                Customer.builder().firstname("Lorince").lastname("Panewe").email("Lori@gmail.com")
                        .build()
        );
        List<Customer> result = customerRepository.findByFirstnameContainsIgnoreCase(thekeyword);
        assertThat(result).isNotNull();
        assertThat(result.size()).isEqualTo(expected.size());
        //This assertion comparing the two list by value
        assertThat(result).usingRecursiveComparison().ignoringFields("id").isEqualTo(expected);

    }

}