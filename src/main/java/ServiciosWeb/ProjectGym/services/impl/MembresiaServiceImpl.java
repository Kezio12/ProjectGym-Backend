package ServiciosWeb.ProjectGym.services.impl;

import ServiciosWeb.ProjectGym.dto.request.MembresiaRequest;
import ServiciosWeb.ProjectGym.dto.response.MembresiaResponse;
import ServiciosWeb.ProjectGym.entities.Membresia;
import ServiciosWeb.ProjectGym.entities.Usuario;
import ServiciosWeb.ProjectGym.exceptions.BadRequestException;
import ServiciosWeb.ProjectGym.exceptions.ResourceNotFoundException;
import ServiciosWeb.ProjectGym.repositories.MembresiaRepository;
import ServiciosWeb.ProjectGym.repositories.UsuarioRepository;
import ServiciosWeb.ProjectGym.services.interfaces.MembresiaService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MembresiaServiceImpl implements MembresiaService {

    private final MembresiaRepository membresiaRepository;
    private final UsuarioRepository usuarioRepository;

    public MembresiaServiceImpl(MembresiaRepository membresiaRepository,
                                UsuarioRepository usuarioRepository) {
        this.membresiaRepository = membresiaRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public MembresiaResponse crearMembresia(MembresiaRequest request) {

        Usuario usuario = usuarioRepository.findById(request.getIdUsuario())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario no encontrado con id: " + request.getIdUsuario()
                ));

        // Validar si ya tiene membresía
        if (usuario.getMembresia() != null) {
            throw new BadRequestException("Este usuario ya tiene una membresía activa");
        }

        Membresia m = new Membresia();
        m.setTipo(request.getTipo());
        m.setFechaInicio(request.getFechaInicio() != null ? request.getFechaInicio() : LocalDate.now());

        // CALCULAR FECHA_FIN AUTOMÁTICAMENTE si hay duración
        if (request.getFechaFin() == null && request.getDuracionDias() != null) {
            m.setFechaFin(m.getFechaInicio().plusDays(request.getDuracionDias()));
        } else {
            m.setFechaFin(request.getFechaFin());
        }

        m.setPrecio(request.getPrecio());
        m.setDuracionDias(request.getDuracionDias());
        m.setEstado(request.getEstado() != null ? request.getEstado() : "ACTIVA");
        m.setUsuario(usuario);

        Membresia guardada = membresiaRepository.save(m);
        return mapToResponse(guardada);
    }

    @Override
    @Transactional(readOnly = true)
    public MembresiaResponse obtenerMembresiaPorId(Integer idMembresia) {
        Membresia m = membresiaRepository.findById(idMembresia)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Membresía no encontrada con id: " + idMembresia
                ));
        return mapToResponse(m);
    }

    @Override
    public MembresiaResponse obtenerMembresiaPorUsuarioId(int usuarioId) {
        // USAR EL MÉTODO QUE SÍ EXISTE en tu MembresiaRepository
        Membresia membresia = membresiaRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "No se encontró membresía para el usuario con id: " + usuarioId
                ));
        return mapToResponse(membresia);
    }

    @Override
    @Transactional(readOnly = true)
    public List<MembresiaResponse> listarMembresias() {
        return membresiaRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MembresiaResponse actualizarMembresia(Integer idMembresia, MembresiaRequest request) {
        Membresia m = membresiaRepository.findById(idMembresia)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Membresía no encontrada con id: " + idMembresia
                ));

        if (request.getTipo() != null) m.setTipo(request.getTipo());
        if (request.getFechaInicio() != null) m.setFechaInicio(request.getFechaInicio());
        if (request.getFechaFin() != null) m.setFechaFin(request.getFechaFin());
        if (request.getPrecio() != null) m.setPrecio(request.getPrecio());
        if (request.getDuracionDias() != null) m.setDuracionDias(request.getDuracionDias());
        if (request.getEstado() != null) m.setEstado(request.getEstado());

        Membresia actualizada = membresiaRepository.save(m);
        return mapToResponse(actualizada);
    }

    @Override
    public void eliminarMembresia(Integer idMembresia) {
        try {
            Membresia m = membresiaRepository.findById(idMembresia)
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "Membresía no encontrada con id: " + idMembresia
                    ));

            System.out.println("🔍 Encontrada membresía a eliminar: " + m.getIdMembresia() + " - Usuario: " + m.getUsuario().getIdUsuario());

            // ✅ IMPORTANTE: Desasociar la membresía del usuario primero
            if (m.getUsuario() != null) {
                Usuario usuario = m.getUsuario();
                usuario.setMembresia(null); // ← Esto es clave!
                usuarioRepository.save(usuario); // ← Guardar el cambio
                System.out.println("✅ Usuario desasociado de membresía");
            }

            membresiaRepository.delete(m);
            System.out.println("✅ Membresía eliminada de la base de datos");

        } catch (Exception e) {
            System.err.println("❌ Error al eliminar membresía: " + e.getMessage());
            e.printStackTrace();
            throw e;
        }
    }

    /* ---- Helper ---- */

    private MembresiaResponse mapToResponse(Membresia m) {
        MembresiaResponse r = new MembresiaResponse();
        r.setIdMembresia(m.getIdMembresia());
        r.setTipo(m.getTipo());
        r.setFechaInicio(m.getFechaInicio());
        r.setFechaFin(m.getFechaFin());
        r.setPrecio(m.getPrecio());
        r.setDuracionDias(m.getDuracionDias());
        r.setEstado(m.getEstado());
        r.setIdUsuario(m.getUsuario().getIdUsuario());
        r.setNombreUsuario(m.getUsuario().getNombre());
        r.setEmailUsuario(m.getUsuario().getEmail());
        return r;
    }
}