package com.AplicacionEstanco.Puros.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;

/**
 * Representa al administrador de la aplicación.
 * Contiene las credenciales necesarias para acceder 
 * al panel de administración del catálogo.
 * 
 * @author Álvaro Allén
 */

@Entity
@Table(name = "Administrador")
public class Administrador {
    
    /**
     * Identificador único del administrador.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private String idAdministrador;
    
    /**
     * Nombre de usuario utilizada para iniciar sesión.
     */
    @Column(name = "Username", unique = true)
    @NotBlank(message = "El username es obligatorio")
    private String username;
    
    /**
     * Contraseña del administrador almacenada de forma cifrada mediante BCrypt.
     */
    @Column(name = "Password", unique = true)
    @NotBlank(message = "La contraseña es obligatoria")
    private String password;

    public Administrador() {
    }

    public Administrador(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public Administrador(String idAdministrador, String username, String password) {
        this.idAdministrador = idAdministrador;
        this.username = username;
        this.password = password;
    }

    public String getIdAdministrador() {
        return idAdministrador;
    }

    public void setIdAdministrador(String idAdministrador) {
        this.idAdministrador = idAdministrador;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
