package m3.customer_service.service;

import lombok.RequiredArgsConstructor;
import m3.customer_service.dto.request.CustomerRequestDTO;
import m3.customer_service.dto.request.LoginRequestDTO;
import m3.customer_service.dto.respone.CustomerResponseDTO;
import m3.customer_service.entity.Customer;
import m3.customer_service.exception.ResourceNotFoundException;
import m3.customer_service.repository.CustomerRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomerService {

    private final CustomerRepository repository;
    private final PasswordEncoder passwordEncoder;

    public CustomerResponseDTO register(
            CustomerRequestDTO dto){

        Customer customer = new Customer();

        customer.setFullName(dto.getFullName());
        customer.setEmail(dto.getEmail());

        customer.setPassword(
                passwordEncoder.encode(
                        dto.getPassword()
                )
        );

        Customer saved =
                repository.save(customer);

        return new CustomerResponseDTO(
                saved.getId(),
                saved.getFullName(),
                saved.getEmail()
        );
    }

    public CustomerResponseDTO getById(Long id){

        Customer customer =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Customer not found with id: "
                                                + id
                                ));

        return new CustomerResponseDTO(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail()
        );
    }

    public CustomerResponseDTO login(
            LoginRequestDTO dto){

        Customer customer =
                repository.findByEmail(dto.getEmail())
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "email or password incorrect"
                                ));

        boolean matched =
                passwordEncoder.matches(
                        dto.getPassword(),
                        customer.getPassword()
                );

        if (!matched) {
            throw new ResourceNotFoundException(
                    "email or password incorrect"
            );
        }

        return new CustomerResponseDTO(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail()
        );
    }
}