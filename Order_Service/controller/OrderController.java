package m3.order_service.controller;
import lombok.RequiredArgsConstructor;
import m3.order_service.dto.request.OrderRequestDTO;
import m3.order_service.dto.respone.OrderResponseDTO;
import m3.order_service.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService service;

    @PostMapping
    public ResponseEntity<OrderResponseDTO>
    createOrder(
            @RequestBody OrderRequestDTO dto){

        return ResponseEntity.ok(
                service.create(dto)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO>
    getOrder(
            @PathVariable Long id){

        return ResponseEntity.ok(
                service.getById(id)
        );
    }
}

