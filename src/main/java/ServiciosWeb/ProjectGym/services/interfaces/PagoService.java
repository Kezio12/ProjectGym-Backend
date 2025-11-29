package ServiciosWeb.ProjectGym.services.interfaces;

import ServiciosWeb.ProjectGym.dto.request.PagoRequest;
import ServiciosWeb.ProjectGym.dto.response.PagoResponse;

import java.util.List;

public interface PagoService {

    PagoResponse crearPago(PagoRequest request);
    PagoResponse obtenerPagoPorId(Integer idPago);
    List<PagoResponse> listarPagos();
    PagoResponse actualizarPago(Integer idPago, PagoRequest request);
    void eliminarPago(Integer idPago);

    List<PagoResponse> obtenerPagosPorUsuario(Integer usuarioId);
    List<PagoResponse> obtenerPagosPorMembresia(Integer membresiaId);
}