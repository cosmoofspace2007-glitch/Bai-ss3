package m3.order_service.service;
import lombok.RequiredArgsConstructor;
import m3.order_service.dto.request.OrderRequestDTO;
import m3.order_service.dto.respone.OrderResponseDTO;
import m3.order_service.entity.Order;
import m3.order_service.exception.BadRequestException;
import m3.order_service.exception.ResourceNotFoundException;
import m3.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;

    public OrderResponseDTO create(
            OrderRequestDTO dto){

        if(dto.getQuantity() <= 0){
            throw new BadRequestException(
                    "Quantity must be greater than 0"
            );
        }

        double fakeProductPrice = 100.0;

        double totalAmount =
                fakeProductPrice * dto.getQuantity();

        Order order = new Order();

        order.setCustomerId(dto.getCustomerId());
        order.setOrderDate(LocalDateTime.now());
        order.setTotalAmount(totalAmount);

        Order saved = repository.save(order);

        return new OrderResponseDTO(
                saved.getId(),
                saved.getCustomerId(),
                saved.getOrderDate(),
                saved.getTotalAmount()
        );
    }

    public OrderResponseDTO getById(Long id){

        Order order =
                repository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Order not found with id: " + id
                                ));

        return new OrderResponseDTO(
                order.getId(),
                order.getCustomerId(),
                order.getOrderDate(),
                order.getTotalAmount()
        );
    }
}
