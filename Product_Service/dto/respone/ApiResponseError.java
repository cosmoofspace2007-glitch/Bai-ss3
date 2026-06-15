package m3.product_service.dto.respone;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ApiResponseError {

    private LocalDateTime timestamp;

    private int status;

    private String error;

    private String message;
}
