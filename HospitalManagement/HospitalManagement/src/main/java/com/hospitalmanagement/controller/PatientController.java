package com.hospitalmanagement.controller;

import com.hospitalmanagement.entity.Patient;
import com.hospitalmanagement.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @PostMapping("/save")
    public ResponseEntity<Patient> savePatient(@RequestBody Patient patient){
        Patient savedPatient = patientService.savePatient(patient);
        return new ResponseEntity<>(savedPatient, HttpStatus.CREATED);
    }


    @GetMapping("/get-all-patients")
    public ResponseEntity<List<Patient>> getAllPatientList(){
        List<Patient> allPatientList = patientService.getAllPatientList();
        return new ResponseEntity<>(allPatientList,HttpStatus.FOUND);
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<Patient> getPatientById(@PathVariable ("id") int id){
        Patient patient = patientService.getPatientById(id);
        return new ResponseEntity<>(patient,HttpStatus.FOUND);
    }

    @DeleteMapping("/delete-by-id/{id}")
    public  ResponseEntity<String> deletePatientById(@PathVariable("id") int id){
        String msg = patientService.deletePatientById(id);
        return new ResponseEntity<>(msg , HttpStatus.OK);
    }
}
