package pro.pushpak.Student.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pro.pushpak.Student.dto.CreateStudentResponseDto;

import java.util.NoSuchElementException;

@RestControllerAdvice
public class GlobalStudentExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<String> handleValidationException(MethodArgumentNotValidException ex){
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Better Luck next time");
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<String> handleNoSuchException(NoSuchElementException ex){

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body("Pls send correct Roll_no");
    }

    @ExceptionHandler(DuplicateStudentException.class)
    public ResponseEntity<String> handleDuplicateException(DuplicateStudentException ex){

        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body("Duplicated Data is pushed");
    }

}
