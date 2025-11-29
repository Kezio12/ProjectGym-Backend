package ServiciosWeb.ProjectGym.repositories;

import ServiciosWeb.ProjectGym.entities.Pago;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PagoRepository extends JpaRepository<Pago, Integer> {

    //Buscar pagos por ID de usuario
    @Query("SELECT p FROM Pago p WHERE p.membresia.usuario.idUsuario = :usuarioId")
    List<Pago> findByMembresiaUsuarioIdUsuario(@Param("usuarioId") Integer usuarioId);

    //Buscar pagos por ID de membresía
    List<Pago> findByMembresiaIdMembresia(Integer membresiaId);

    //Buscar pagos por estado
    List<Pago> findByEstado(String estado);
}