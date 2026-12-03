package com.cwa.crud_java.repository;
import com.cwa.crud_java.entity.Vehicule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehiculeRepository  extends JpaRepository<Vehicule, Long> {
    boolean existsByImmatriculationIgnoreCase(String immatriculation);
    
}