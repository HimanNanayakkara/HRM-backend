package iil.learning.hrm.exception;

import iil.learning.hrm.commonDtos.ErrorResponse;
import iil.learning.hrm.commonDtos.ErrorDetail;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleValidation(MethodArgumentNotValidException ex){
        List<ErrorDetail> details= ex.getBindingResult().getFieldErrors().stream()
                .map(error->ErrorDetail.builder().field(error.getField()).issue(error.getDefaultMessage()).build()).toList();
        ErrorResponse response=ErrorResponse.builder().success(false).statusCode(422).error(
                ErrorResponse.Error.builder().code("VALIDATION_FAILED").message("Validation failed").details(details).build()
        ).build();
        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY)
                .body(response);
    }
}
