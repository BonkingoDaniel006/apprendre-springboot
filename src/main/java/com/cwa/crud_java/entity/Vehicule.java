package com.cwa.crud_java.entity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name = "Vehicules")
public class Vehicule {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 80)
    private String marque;
    @Column(nullable = false, length=80)
    private String modele;
    @Column(nullable = false)
    private Integer annee;
    @Column(nullable = false, unique = true, length = 20 )
    private String immatriculation;

    protected Vehicule(){
        //sans argument (requis par JPA)
    }

    public Vehicule(String marque, String modele, Integer annee, String immatriculation){
        this.marque = marque;
        this.modele = modele;
        this.annee = annee;
        this.immatriculation = immatriculation;
    }

    public Long getId() {return id;}
    public String getMarque() {return marque;}
    public String getModele() {return modele;}
    public Integer getAnnee() {return annee; }
    public String getImmatriculation() { return immatriculation;}
    public void setMarque(String marque) { this.marque = marque;}
    public void setModele(String modele) { this.modele = modele;}
    public void setAnnee(Integer annee) { this.annee = annee;}
    public void setImmatriculation (String immatriculation) { this.immatriculation = immatriculation;}


}
