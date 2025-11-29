package ServiciosWeb.ProjectGym.entities;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Pago")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idPago;

    private LocalDate fecha;
    private double monto;
    private String estado; //PENDIENTE, COMPLETADO, FALLIDO, CANCELADO, REEMBOLSADO
    private String metodoPago; //EFECTIVO, TARJETA, TRANSFERENCIA
    private String referencia; //Número de referencia o transacción
    private LocalDateTime fechaCreacion; //Cuándo se creó el registro
    private LocalDateTime fechaActualizacion; //Última actualización

    // Relación N:1 con Membresia
    @ManyToOne
    @JoinColumn(name = "idMembresia", nullable = false)
    private Membresia membresia;

    // Constructor para valores por defecto
    @PrePersist
    protected void onCreate() {
        fechaCreacion = LocalDateTime.now();
        fechaActualizacion = LocalDateTime.now();
        if (estado == null) {
            estado = "PENDIENTE";
        }
    }

    @PreUpdate
    protected void onUpdate() {
        fechaActualizacion = LocalDateTime.now();
    }
}