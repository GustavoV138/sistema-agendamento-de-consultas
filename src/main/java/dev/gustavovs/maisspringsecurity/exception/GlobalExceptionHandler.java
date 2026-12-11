package dev.gustavovs.maisspringsecurity.exception;

import dev.gustavovs.maisspringsecurity.exception.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.springframework.http.HttpStatus.TOO_MANY_REQUESTS;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AppointmentNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleAppointmentNotFoundException(AppointmentNotFoundException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getHttpStatus(), exception.getMessage());
        problemDetail.setTitle("Appointment not found.");
        return ResponseEntity.status(exception.getHttpStatus()).body(problemDetail);
    }

    @ExceptionHandler(AppointmentStartTimeNotAvailableException.class)
    public ResponseEntity<ProblemDetail> handleAppointmentStartTimeNotAvailableException(AppointmentStartTimeNotAvailableException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getHttpStatus(), exception.getMessage());
        problemDetail.setTitle("Start time not available.");
        return ResponseEntity.status(exception.getHttpStatus()).body(problemDetail);
    }

    @ExceptionHandler(PatientNotFoundException.class)
    public ResponseEntity<ProblemDetail> handlePatientNotFoundException(PatientNotFoundException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getHttpStatus(), exception.getMessage());
        problemDetail.setTitle("Patient not found.");
        return ResponseEntity.status(exception.getHttpStatus()).body(problemDetail);
    }

    @ExceptionHandler(PatientPhoneNumberNotFoundException.class)
    public ResponseEntity<ProblemDetail> handlePatientPhoneNumberNotFoundException(PatientPhoneNumberNotFoundException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getHttpStatus(), exception.getMessage());
        problemDetail.setTitle("Patient phone number not found.");
        return ResponseEntity.status(exception.getHttpStatus()).body(problemDetail);
    }

    @ExceptionHandler(PaymentNotFoundException.class)
    public ResponseEntity<ProblemDetail> handlePaymentNotFoundException(PaymentNotFoundException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getHttpStatus(), exception.getMessage());
        problemDetail.setTitle("Payment not found.");
        return ResponseEntity.status(exception.getHttpStatus()).body(problemDetail);
    }

    @ExceptionHandler(PaymentIsAlreadyDone.class)
    public ResponseEntity<ProblemDetail> handlePaymentIsAlreadyDone(PaymentIsAlreadyDone exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getHttpStatus(), exception.getMessage());
        problemDetail.setTitle("Payment already confirmed.");
        return ResponseEntity.status(exception.getHttpStatus()).body(problemDetail);
    }

    @ExceptionHandler(EmailAlreadyInUseException.class)
    public ResponseEntity<ProblemDetail> handleEmailAlreadyInUseException(EmailAlreadyInUseException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getHttpStatus(), exception.getMessage());
        problemDetail.setTitle("Email already in use.");
        return ResponseEntity.status(exception.getHttpStatus()).body(problemDetail);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        List<FieldError> fieldErrors = exception.getBindingResult().getFieldErrors();

        Map<String, String> errors = new HashMap<>();

        fieldErrors.forEach(
                error -> errors.put(error.getField(), error.getDefaultMessage())
        );

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(exception.getStatusCode(), "Validation failed for some arguments on JSON request.");
        problemDetail.setTitle("One or more invalid fields.");
        problemDetail.setProperty("Invalid fields", errors);

        return ResponseEntity.status(exception.getStatusCode()).body(problemDetail);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ProblemDetail> handleHttpMessageNotReadableException(HttpMessageNotReadableException exception) {

        String detail = " One or more values cannot be deserialized. Check input examples: { 'title': 'Title example', 'description': 'Description example', " +
                "'startAppointment': 'LocalDateTime as: (2026-12-21T14:30:00)', 'patientName': 'Name example', 'patientPhoneNumber': '00912345678', " +
                "'patientBirthday': 'LocalDate as: (1994-03-22)'}";

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail);
        problemDetail.setTitle("Error during JSON parse.");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    @ExceptionHandler(DemoLimitExceededException.class)
    public ResponseEntity<ProblemDetail> handleDemoLimitExceededException(DemoLimitExceededException exception) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(TOO_MANY_REQUESTS, exception.getMessage());
        problemDetail.setTitle("Limite da demo atingido.");
        return ResponseEntity.status(TOO_MANY_REQUESTS).body(problemDetail);
    }

//    Need implementation: MethodArgumentTypeMismatchException. Similar as method above.
}
