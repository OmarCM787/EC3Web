package com.FChicken.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.FChicken.model.Promociones;
import com.FChicken.repository.PromocionesRepository;

@Service
public class PromocionesService {

    private final PromocionesRepository promocionesRepository;

    public PromocionesService(PromocionesRepository promocionesRepository) {
        this.promocionesRepository = promocionesRepository;
    }

    public List<Promociones> obtenerTodos() {
        return promocionesRepository.findAll();
    }

    public Promociones obtenerPorId(Long id) {
        return promocionesRepository.findById(id).orElse(null);
    }

    public Promociones registrar(Promociones promocionesRequest) {
        Promociones promociones = Promociones.builder()
                .nombre(promocionesRequest.getNombre())
                .descripcion(promocionesRequest.getDescripcion())
                .fecha_ini(promocionesRequest.getFecha_ini())
                .fecha_fin(promocionesRequest.getFecha_fin())
                .tipo(promocionesRequest.getTipo())
                .estado(promocionesRequest.getEstado())
                .build();

        return promocionesRepository.save(promociones);
    }

    public Promociones actualizar(Long id, Promociones promocionesRequest) {
        Optional<Promociones> optionalPromociones = promocionesRepository.findById(id);

        if (optionalPromociones.isPresent()) {
            Promociones existente = optionalPromociones.get();
            existente.setNombre(promocionesRequest.getNombre());
            existente.setDescripcion(promocionesRequest.getDescripcion());
            existente.setFecha_ini(promocionesRequest.getFecha_ini());
            existente.setFecha_fin(promocionesRequest.getFecha_fin());
            existente.setTipo(promocionesRequest.getTipo());
            existente.setEstado(promocionesRequest.getEstado());

            return promocionesRepository.save(existente);
        }
        return null;
    }

    public boolean eliminar(Long id) {
        if (promocionesRepository.existsById(id)) {
            promocionesRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
