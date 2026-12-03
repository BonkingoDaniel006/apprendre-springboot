package com.cwa.crud_java.service;

import com.cwa.crud_java.dto.VehiculeResponse;
import com.cwa.crud_java.entity.Vehicule;
import com.cwa.crud_java.repository.VehiculeRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class VehiculeService {
    private final VehiculeRepository repository;

    public VehiculeService(VehiculeRepository repository) {
        this.repository = repository;
    }

    private Vehicule trouverEntite(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Véhicule introuvable")
        );
    }

    private void verifierImmatriculationDisponible(String immatriculation, Long idIgnore) {
        boolean dejaUtilisee = repository.existsByImmatriculationIgnoreCase(immatriculation);
        boolean memeVehicule = idIgnore != null
            && repository.findById(idIgnore)
                .map(vehicule -> vehicule.getImmatriculation().equalsIgnoreCase(immatriculation))
                .orElse(false);
        if (dejaUtilisee && !memeVehicule) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Cette immatriculation est déjà utilisée"
            );
        }
    }

    private VehiculeResponse versResponse(Vehicule vehicule) {
        return new VehiculeResponse(
            vehicule.getId(), vehicule.getMarque(), vehicule.getModele(),
            vehicule.getAnnee(), vehicule.getImmatriculation()
        );
    }
}