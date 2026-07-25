package com.AplicacionEstanco.Puros.repository;

import com.AplicacionEstanco.Puros.entity.Administrador;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Repositorio encargado del acceso a los datos de la entidad
 * {@link Administrador}.
 * <p>
 * Proporciona las operaciones CRUD básicas heredadas de 
 * {@link JpaRepository} y métodos específicos para la autenticación
 * de administradores.
 * </p>
 *
 * @author Álvaro Allén
 */

@Repository
public interface AdministradorRepository extends JpaRepository<Administrador, Long>{
    
    /**
     * Busca un administrador por su nombre de usuario distinguiendo entre 
     * mayúsculas y minúsculas.
     * <p>
     * La consulta utiliza la cláusula {@code BINARY} de MySQL para realizar 
     * una comparación sensible a las mayúsculas y minúsculas del campo 
     * {@code username}.
     * </p>
     * 
     * @param username Nombre del usuario del administrador.
     * @return Un {@link Optional} que contiene el administrador si existe;
     * en caso contrario, un {@link Optional} vacío.
     */
    @Query(value = """
        SELECT *
        FROM administrador
        WHERE BINARY username = :username
        """, nativeQuery = true)
    Optional<Administrador> findByUsername(@Param("username") String username);
}
