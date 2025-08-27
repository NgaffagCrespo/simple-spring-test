package springunitest.demo.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import springunitest.demo.entities.Customer;

import java.util.List;
import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer,Long> {
    public Optional<Customer> findByEmail(String email);
    public List<Customer> findByFirstnameContainsIgnoreCase(String keyword);
}
