/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Puro;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 *
 * @author Álvaro Allén
 */
public interface PuroRepository extends JpaRepository<Puro, Long>{
    
    Optional<Puro> findByNombre(String nombre);
}
