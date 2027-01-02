package project.notification.config;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import project.notification.entities.errors.BaseError;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseError.class)
    public ResponseEntity<ErrorResponse> handleBaseError(BaseError exception) {

        return ResponseEntity
                .status(exception.getStatus())
                .body(new ErrorResponse(
                        exception.getErrorCode()
                ));
    }

    public record ErrorResponse(String errorCode) {
    }
}