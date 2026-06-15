package m3.order_service.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderRequestDTO {

    private Long customerId;

    private Integer quantity;
}
