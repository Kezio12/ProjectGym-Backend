package ServiciosWeb.ProjectGym.dto.response;

import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class PagoResponse {
    private int idPago;
    private LocalDate fecha;
    private double monto;
    private String estado;
    private String metodoPago;
    private String referencia;
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaActualizacion;
    private int idMembresia;

    // Campos adicionales para frontend
    private String tipoMembresia;
    private String nombreUsuario;
    private String emailUsuario;
}
