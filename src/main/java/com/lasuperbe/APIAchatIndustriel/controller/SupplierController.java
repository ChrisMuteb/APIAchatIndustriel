package com.lasuperbe.APIAchatIndustriel.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/supplier")
public class SupplierController {

    @GetMapping("/")
    public ResponseEntity<String> testSupplier(){
        return ResponseEntity.status(HttpStatus.OK).body("Supplier is up and running!");
    }
}
