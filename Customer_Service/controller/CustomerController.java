package m3.customer_service.controller;

import lombok.RequiredArgsConstructor;
import m3.customer_service.dto.request.CustomerRequestDTO;
import m3.customer_service.dto.request.LoginRequestDTO;
import m3.customer_service.dto.respone.CustomerResponseDTO;
import m3.customer_service.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService service;

    @PostMapping("/register")
    public ResponseEntity<CustomerResponseDTO>
    register(
            @RequestBody CustomerRequestDTO dto){

        return ResponseEntity.ok(
                service.register(dto)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO>
    getCustomer(@PathVariable Long id){

        return ResponseEntity.ok(
                service.getById(id)
        );
    }

    @PutMapping("/login")
    public ResponseEntity<CustomerResponseDTO>
    login(
            @RequestBody LoginRequestDTO dto){

        return ResponseEntity.ok(
                service.login(dto)
        );
    }
}

