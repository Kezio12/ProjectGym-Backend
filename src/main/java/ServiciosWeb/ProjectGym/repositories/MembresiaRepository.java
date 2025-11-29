package ServiciosWeb.ProjectGym.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ServiciosWeb.ProjectGym.entities.Membresia;
import org.springframework.data.repository.query.Param;
import java.util.Optional;

public interface MembresiaRepository extends JpaRepository<Membresia, Integer> {

    @Query("SELECT COUNT(m) FROM Membresia m WHERE m.fechaFin >= CURRENT_DATE")
    Long countActiveMemberships();

    //Metodo: Buscar membresia por ID de Usuario
    @Query("SELECT m FROM Membresia m WHERE m.usuario.idUsuario = :idUsuario")
    Optional<Membresia> findByUsuarioId(@Param("idUsuario") int idUsuario);
}