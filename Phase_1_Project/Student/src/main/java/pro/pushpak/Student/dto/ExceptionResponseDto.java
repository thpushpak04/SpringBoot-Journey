package pro.pushpak.Student.dto;

import org.springframework.validation.FieldError;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public class ExceptionResponseDto {

    private LocalDateTime time;
    private int value;
    private String message;
    private String path;
    //private Map<String, String> errors;

    public ExceptionResponseDto(LocalDateTime time, int value, String message, String path) {
        this.time = time;
        this.value = value;
        this.message = message;
        this.path = path;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
