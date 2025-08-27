package springunitest.demo.mappers;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import springunitest.demo.dtos.CustomerDTO;
import springunitest.demo.entities.Customer;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerMapper {
    private ModelMapper modelMapper = new ModelMapper();

    // This will return a CustomerDto coming from a customer class
    public CustomerDTO fromCustomer(Customer customer){
        return modelMapper.map(customer,CustomerDTO.class);
    }

    //This will return a Customer coming from a CustomerDto class
    public Customer fromCustomerDto (CustomerDTO customerDTO){
        return modelMapper.map(customerDTO, Customer.class);
    }

    //This will return a List of Dto from a List of Customer class
    public List<CustomerDTO> fromListofCustomer(List<Customer> customerList){
        return customerList.stream().map(customer -> modelMapper.map(customer,CustomerDTO.class)).collect(Collectors.toList());
    }
}
