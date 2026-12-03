package com.cwa.crud_java.dto;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record VehiculeRequest(
    @NotBlank @Size(max = 80) String marque,
    @NotBlank @Size(max = 80) String modele,
    @NotNull @Min(1886) @Max(2100) Integer annee,
    @NotBlank @Size (max = 20) String immatriculation
) {}
