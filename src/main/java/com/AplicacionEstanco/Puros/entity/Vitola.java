package com.AplicacionEstanco.Puros.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

/**
 * Representa una vitola de un puro.
 * Una vitola define el formato o tamaño comercial del puro,
 * permitiendo clasificar las diferentes productos del catálogo.
 * 
 * @author Álvaro Allén
 */

@Entity
@Table(name = "Vitola")
public class Vitola {
    
    /**
     * Identificador único de la vitola.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idVitola;
    
    /**
     * Nombre de la vitola.
     */
    @Column(name = "nombre")
    @NotBlank(message = "El nombre de la vitola es obligatorio")
    private String nombre;
    
    /**
     * Lista de puros que pertenecen a esta vitola.
     */
    @OneToMany(mappedBy = "vitola")
    private List<Puro> puros;

    public Vitola() {
    }

    public Vitola(String nombre, List<Puro> puros) {
        this.nombre = nombre;
        this.puros = puros;
    }

    public Vitola(Long idVitola, String nombre, List<Puro> puros) {
        this.idVitola = idVitola;
        this.nombre = nombre;
        this.puros = puros;
    }

    public Long getIdVitola() {
        return idVitola;
    }

    public void setIdVitola(Long idVitola) {
        this.idVitola = idVitola;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Puro> getPuros() {
        return puros;
    }

    public void setPuros(List<Puro> puros) {
        this.puros = puros;
    }
}
