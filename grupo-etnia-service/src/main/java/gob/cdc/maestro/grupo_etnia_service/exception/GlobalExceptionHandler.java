package gob.cdc.maestro.grupo_etnia_service.exception;

import jakarta.validation.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindException;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.ServletWebRequest;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    /* -------------------- Helpers -------------------- */
    private ResponseEntity<Object> build(HttpStatus status, String message, WebRequest request, List<ApiFieldError> fields) {
        String path = (request instanceof ServletWebRequest swr)
                ? swr.getRequest().getRequestURI()
                : "";
        ApiError body = new ApiError(
                Instant.now(),
                status.value(),
                status.getReasonPhrase(),
                message,
                path,
                fields == null || fields.isEmpty() ? null : fields
        );
        return ResponseEntity.status(status).body(body);
    }

    private List<ApiFieldError> toFieldErrors(BindException ex) {
        return ex.getBindingResult().getFieldErrors().stream()
                .map(fe -> new ApiFieldError(
                        fe.getField(),
                        fe.getDefaultMessage(),
                        safeRejected(fe)))
                .collect(Collectors.toList());
    }

    private Object safeRejected(FieldError fe) {
        Object v = fe.getRejectedValue();
        // Evitar imprimir binarios/objetos complejos
        return (v == null || v instanceof Number || v instanceof String || v instanceof Boolean) ? v : String.valueOf(v);
    }

    /* -------------------- Overrides de Spring -------------------- */

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return build(HttpStatus.BAD_REQUEST, "Validación fallida en el cuerpo de la solicitud.", request, toFieldErrors(ex));
    }

    @ExceptionHandler(DuplicateResourceException.class)
    public ResponseEntity<Object> duplicate(DuplicateResourceException ex, ServletWebRequest req) {
        return build(HttpStatus.CONFLICT, ex.getMessage(), req, null);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return build(HttpStatus.BAD_REQUEST, "Cuerpo JSON inválido o malformado.", request, null);
    }

    @Override
    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(
            HttpRequestMethodNotSupportedException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return build(HttpStatus.METHOD_NOT_ALLOWED, "Método HTTP no permitido.", request, null);
    }

    @Override
    protected ResponseEntity<Object> handleNoHandlerFoundException(
            NoHandlerFoundException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        return build(HttpStatus.NOT_FOUND, "Ruta no encontrada.", request, null);
    }

    /* -------------------- Tus excepciones / otras comunes -------------------- */

    @ExceptionHandler(EthnicityGroupNotFoundException.class)
    public ResponseEntity<Object> notFound(EthnicityGroupNotFoundException ex, ServletWebRequest req) {
        return build(HttpStatus.NOT_FOUND, ex.getMessage(), req, null);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Object> handleConstraintViolation(ConstraintViolationException ex, WebRequest request) {
        List<ApiFieldError> fields = ex.getConstraintViolations().stream()
                .map(cv -> new ApiFieldError(
                        cv.getPropertyPath() == null ? null : cv.getPropertyPath().toString(),
                        cv.getMessage(),
                        cv.getInvalidValue()))
                .collect(Collectors.toList());
        return build(HttpStatus.BAD_REQUEST, "Validación fallida en parámetros.", request, fields);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<Object> handleTypeMismatch(MethodArgumentTypeMismatchException ex, WebRequest request) {
        String msg = "Tipo de dato inválido para el parámetro '" + ex.getName() + "'.";
        return build(HttpStatus.BAD_REQUEST, msg, request, null);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<Object> handleDataIntegrity(DataIntegrityViolationException ex, WebRequest request) {
        log.warn("Conflicto de integridad de datos", ex);
        return build(HttpStatus.CONFLICT, "Conflicto de integridad de datos.", request, null);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Object> handleAll(Exception ex, WebRequest request) {
        log.error("Error no controlado", ex);
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Ocurrió un error interno.", request, null);
    }
}