package com.example.appointmentservice.controller;
import com.example.appointmentservice.response.ApiResponseError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
@RestController
public class AppointmentController {

    private final RestTemplate restTemplate = new RestTemplate();

    @Retry(
            name = "patientRetry",
            fallbackMethod = "getDoctorFallback"
    )
    @CircuitBreaker(
            name = "doctorServiceCB",
            fallbackMethod = "getDoctorFallback"
    )
    @GetMapping("/appointment")
    public Object createAppointment() {
    ...
    }
    @CircuitBreaker(
            name = "doctorServiceCB",
            fallbackMethod = "getDoctorFallback"
    )
    @GetMapping("/appointment")
    public Object createAppointment() {

        String response = restTemplate.getForObject(
                "http://localhost:8082/doctor/check",
                String.class
        );

        return "Appointment created - " + response;
    }


    public ApiResponseError getDoctorFallback(Exception ex) {

        return new ApiResponseError(
                "Hiện tại không thể kiểm tra thông tin bác sĩ, vui lòng thử lại sau vài giây"
        );
    }
}