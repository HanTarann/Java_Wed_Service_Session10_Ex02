package ra.edu.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import ra.edu.model.dto.response.ApiDataResponse;

import java.util.HashMap;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // =========================================
    // VALIDATION EXCEPTION
    // =========================================
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiDataResponse<Map<String, String>>>
    handleMethodArgument(
            MethodArgumentNotValidException me
    ) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : me.getFieldErrors()) {

            errors.put(
                    error.getField(),
                    error.getDefaultMessage()
            );
        }

        log.warn("{} - {} - {}",
                "SYSTEM",
                "VALIDATION ERROR",
                errors);

        return new ResponseEntity<>(

                new ApiDataResponse<>(

                        false,
                        "Dữ liệu không hợp lệ",
                        null,
                        errors,
                        HttpStatus.BAD_REQUEST
                ),

                HttpStatus.BAD_REQUEST
        );
    }

    // =========================================
    // NO SUCH ELEMENT
    // =========================================
    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ApiDataResponse<String>>
    handleNoSuchElement(
            NoSuchElementException ne
    ) {

        log.warn("{} - {} - {}",
                "SYSTEM",
                "NOT FOUND",
                ne.getMessage());

        return new ResponseEntity<>(

                new ApiDataResponse<>(

                        false,
                        "Không tìm thấy dữ liệu",
                        null,
                        ne.getMessage(),
                        HttpStatus.NOT_FOUND
                ),

                HttpStatus.NOT_FOUND
        );
    }

    // =========================================
    // RUNTIME EXCEPTION
    // =========================================
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ApiDataResponse<String>>
    handleRuntimeException(
            RuntimeException re
    ) {

        log.warn("{} - {} - {}",
                "SYSTEM",
                "BUSINESS ERROR",
                re.getMessage());

        return new ResponseEntity<>(

                new ApiDataResponse<>(

                        false,
                        re.getMessage(),
                        null,
                        re.getMessage(),
                        HttpStatus.BAD_REQUEST
                ),

                HttpStatus.BAD_REQUEST
        );
    }

    // =========================================
    // SYSTEM EXCEPTION
    // =========================================
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiDataResponse<String>>
    handleException(
            Exception ex
    ) {

        log.error("{} - {} - {}",
                "SYSTEM",
                "SYSTEM ERROR",
                ex.getMessage(),
                ex);

        return new ResponseEntity<>(

                new ApiDataResponse<>(

                        false,
                        "Có lỗi hệ thống xảy ra",
                        null,
                        ex.getLocalizedMessage(),
                        HttpStatus.INTERNAL_SERVER_ERROR
                ),

                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }
}