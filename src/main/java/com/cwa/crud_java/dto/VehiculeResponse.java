package com.cwa.crud_java.dto;

public record VehiculeResponse(
    Long id, String marque, String modele, Integer annee, String immatriculaion
) {}