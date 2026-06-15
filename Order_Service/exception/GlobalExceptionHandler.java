package m3.order_service.exception;
import m3.order_service.dto.respone.ApiResponseError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ApiResponseError>
    handleBadRequest(BadRequestException ex){

        ApiResponseError error =
                new ApiResponseError(
                        LocalDateTime.now(),
                        400,
                        "BAD_REQUEST",
                        ex.getMessage()
                );

        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseError>
    handleNotFound(ResourceNotFoundException ex){

        ApiResponseError error =
                new ApiResponseError(
                        LocalDateTime.now(),
                        404,
                        "NOT_FOUND",
                        ex.getMessage()
                );

        return ResponseEntity.status(404).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponseError>
    handleServerError(Exception ex){

        ApiResponseError error =
                new ApiResponseError(
                        LocalDateTime.now(),
                        500,
                        "INTERNAL_SERVER_ERROR",
                        ex.getMessage()
                );

        return ResponseEntity.status(500).body(error);
    }
}