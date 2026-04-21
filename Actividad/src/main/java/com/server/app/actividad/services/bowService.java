package com.server.app.actividad.services;

import com.server.app.actividad.model.Bow;
import com.server.app.actividad.repositories.bowRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class bowService {

    private final bowRepository bowRepository;

    public List<Bow> filtrarPorVirusBase(String virusBase) {
        return bowRepository.findAll()
                .stream()
                .filter(bow -> bow.getVirusBase().equalsIgnoreCase(virusBase))
                .toList();
    }

    public List<Bow> filtrarPorEstadoActual(String estadoActual) {
        return bowRepository.findAll()
                .stream()
                .filter(bow -> bow.getEstadoActual().equalsIgnoreCase(estadoActual))
                .toList();
    }

    public List<String> obtenerVirusActivosSinRepeticion() {
        return bowRepository.findAll()
                .stream()
                .filter(bow -> bow.getEstadoActual().equalsIgnoreCase("En libertad"))
                .map(Bow::getVirusBase)
                .distinct()
                .toList();
    }
}