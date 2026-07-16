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
 * Representa una marca de puros presente en el catálogo.
 * Permite clasificar los puros según el fabricante al que 
 * pertenecen.
 * 
 * @author Álvaro Allén
 */

@Entity
@Table(name = "Marca")
public class Marca {
    
    /**
     * Identificador único de la marca.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMarca;
    
    /**
     * Nombre de la marca.
     */
    @Column(name = "Nombre")
    @NotBlank(message = "El nombre de la marca es obligatorio")
    private String nombre;
    
    /**
     * Lista de puros pertenecientes a esta marca.
     */
    @OneToMany(mappedBy = "marca")
    private List<Puro> puros;

    public Marca() {
    }

    public Marca(String nombre, List<Puro> puros) {
        this.nombre = nombre;
        this.puros = puros;
    }

    public Marca(Long idMarca, String nombre, List<Puro> puros) {
        this.idMarca = idMarca;
        this.nombre = nombre;
        this.puros = puros;
    }

    public Long getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(Long idMarca) {
        this.idMarca = idMarca;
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
