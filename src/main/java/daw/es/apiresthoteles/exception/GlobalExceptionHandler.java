package daw.es.apiresthoteles.exception;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

     @ExceptionHandler
    public ResponseEntity<?> HotelNotFoundExceptionHandler(HotelNotFoundException ex) {
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error(ex.getMessage()));
     }


     @ExceptionHandler
    public ResponseEntity<?> HabitacionNotFoundHandler(HabitacionNotFoundException ex) {
         return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error(ex.getMessage()));
     }


    private Map<String, Object> error(String mensaje) {
        return Map.of(
                "error", mensaje,
                "timestamp", LocalDateTime.now()
        );
    }

}
