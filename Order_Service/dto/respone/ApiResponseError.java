package m3.order_service.dto.respone;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
public class ApiResponseError {

    private LocalDateTime timestamp;

    private int status;

    private String error;

    private String message;
}