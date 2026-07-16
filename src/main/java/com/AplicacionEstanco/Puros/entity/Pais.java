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
 * Representa un país de origen de los puros del catálogo.
 * Permite clasificar los puros según el país en el que han
 * sido elaborados.
 * 
 * @author Álvaro Allén
 */

@Entity
@Table(name = "Pais")
public class Pais {
    
    /**
     * Identificador único del país.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPais;
    
    /**
     * Nombre del país.
     */
    @Column(name = "Nombre")
    @NotBlank(message = "El nombre del pais es obligatorio")
    private String nombre;
    
    /**
     * Lista de puros cuyo país de origen corresponde a este país.
     */
    @OneToMany(mappedBy = "pais")
    private List<Puro> puros;

    public Pais() {
    }

    public Pais(String nombre, List<Puro> puros) {
        this.nombre = nombre;
        this.puros = puros;
    }

    public Pais(Long idPais, String nombre, List<Puro> puros) {
        this.idPais = idPais;
        this.nombre = nombre;
        this.puros = puros;
    }

    public Long getIdPais() {
        return idPais;
    }

    public void setIdPais(Long idPais) {
        this.idPais = idPais;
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
