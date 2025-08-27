package springunitest.demo.mappers;

import org.assertj.core.api.AssertionsForClassTypes;
import org.junit.jupiter.api.Test;
import springunitest.demo.dtos.CustomerDTO;
import springunitest.demo.entities.Customer;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class CustomerMapperTest {

    CustomerMapper mapperUnderTest = new CustomerMapper();

    //This test must given a customerDto coming from a customer
    @Test
    public void shouldMapCustomerToCustomerDto(){
        Customer fromcustomer =  Customer.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                .build();
        CustomerDTO expectedcustomer =  CustomerDTO.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                .build();
        CustomerDTO result = mapperUnderTest.fromCustomer(fromcustomer);
        assertThat(result).isNotNull();
        assertThat(expectedcustomer).usingRecursiveComparison().isEqualTo(result);
    }

    //This test must given a customer coming from a customerDto
    @Test
    public void shouldMapCustomerDtoToCustomer(){

        Customer expectedcustomer =  Customer.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                .build();
        CustomerDTO fromcustomerDto =  CustomerDTO.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                .build();
        Customer result = mapperUnderTest.fromCustomerDto(fromcustomerDto);
        assertThat(result).isNotNull();
        assertThat(expectedcustomer).usingRecursiveComparison().isEqualTo(result);
    }

    //This test must given a ListcustomerDto coming from a Listcustomer
    @Test
    public void shouldMapListCustomerToListCustomerDto(){
        List<CustomerDTO> expectedDTOList = List.of(
                CustomerDTO.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                        .build(),
                CustomerDTO.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                        .build()
        );
        List<Customer> fromcustomerList = List.of(
                Customer.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                        .build(),
                Customer.builder().id(1L).firstname("Ngaffag").lastname("Crespo").email("roy@gmail.com")
                        .build()
        );
        List<CustomerDTO> result = mapperUnderTest.fromListofCustomer(fromcustomerList);
        assertThat(result).isNotNull();
        assertThat(expectedDTOList).usingRecursiveComparison().isEqualTo(result);
    }

    //This will return an exception because a null object given
    @Test
    public void shouldNotMapNullCustomerToCustomerDto(){
        Customer fromcustomer = null;
        assertThatThrownBy(()->mapperUnderTest.fromCustomer(fromcustomer))
                .isInstanceOf(IllegalArgumentException.class);
    }
}