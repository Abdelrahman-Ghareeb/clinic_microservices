package com.microservices.doctor.controller;

import com.microservices.doctor.dto.PatientDto;
import com.microservices.doctor.dto.PatientDtoRequest;
import com.microservices.doctor.proxy.PatientProxy;
import com.microservices.doctor.service.DoctorPatientService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
public class DoctorPatientController {

    @Autowired
    private DoctorPatientService doctorPatientService;



    @GetMapping("/doctor-patient/{name}")
    public String getDoctorPatient(@PathVariable String name) {


        return doctorPatientService.getPatient(name);
    }

    @GetMapping("/doctor-patient-by-id/{id}")
    @CircuitBreaker(name = "getPatient",fallbackMethod = "getDefaultPatient")
    public PatientDto getDoctorPatientById(@PathVariable long id) {


        return doctorPatientService.getPatientById(id);
    }

    @GetMapping("/doctor-patient/list")
    public List<PatientDto> listAllPatients(){
        log.info("listAllPatients() called");
        return doctorPatientService.findAllPatients();

    }

    @PostMapping("/add")
    public PatientDtoRequest addPatient(@RequestBody PatientDtoRequest patient){

        log.info("addPatient() called with patient: {}", patient);
        return doctorPatientService.savePatient(patient);
    }

    public PatientDto getDefaultPatient(Exception e){
        return PatientDto.builder().name("there is an issue with this service , please try later")
                .age(0).id(0L).build();
    }

}
