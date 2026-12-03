package com.cwa.crud_java.controller;

import com.cwa.crud_java.service.VehiculeService;
import com.cwa.crud_java.dto.VehiculeRequest;
import com.cwa.crud_java.dto.VehiculeResponse;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import jakarta.validation.Valid;
import java.net.URI;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@RestController
@RequestMapping("/api/vehicules")
public class VehiculeController {
    private final VehiculeService service;

    public VehiculeController(VehiculeService service) {
        this.service = service;
    }
    @PostMapping 
    public ResponseEntity<VehiculeResponse> creer(
        @Valid @RequestBody VehiculeRequest request
    ){
        VehiculeResponse cree = service.creer(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
            .path("/{id}").buildAndExpand(cree.id()).toUri();
            return ResponseEntity.created( location).body(cree);
    }
}