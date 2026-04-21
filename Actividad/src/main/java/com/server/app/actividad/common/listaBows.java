package com.server.app.actividad.common;

import com.server.app.actividad.model.Bow;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class listaBows {

    private final List<Bow> bows;

    public listaBows() {
        this.bows = new ArrayList<>();

        this.bows.add(Bow.builder()
                .id(1L)
                .nombreEspecimen("Licker-1")
                .virusBase("T-Virus")
                .nivelPeligro(4)
                .puntoDebilFisico("Abdomen")
                .estadoActual("En libertad")
                .ultimaUbicacionReportada("Comisaría")
                .posibleOrigenUniversidad("Laboratorio de química")
                .build());

        this.bows.add(Bow.builder()
                .id(2L)
                .nombreEspecimen("Hunter-1")
                .virusBase("T-Virus")
                .nivelPeligro(3)
                .puntoDebilFisico("Cuello")
                .estadoActual("Contenido")
                .ultimaUbicacionReportada("Laboratorio")
                .posibleOrigenUniversidad("Laboratorio de biología")
                .build());

        this.bows.add(Bow.builder()
                .id(3L)
                .nombreEspecimen("Tyrant-1")
                .virusBase("T-Virus")
                .nivelPeligro(5)
                .puntoDebilFisico("Brazo")
                .estadoActual("En libertad")
                .ultimaUbicacionReportada("Mansión")
                .posibleOrigenUniversidad("Laboratorio de investigación")
                .build());

        this.bows.add(Bow.builder()
                .id(4L)
                .nombreEspecimen("Tyrant-2")
                .virusBase("G-Virus")
                .nivelPeligro(4)
                .puntoDebilFisico("Ojos")
                .estadoActual("Eliminado")
                .ultimaUbicacionReportada("Laboratorio")
                .posibleOrigenUniversidad("Aula de microbiología")
                .build());

        this.bows.add(Bow.builder()
                .id(5L)
                .nombreEspecimen("Hunter-2")
                .virusBase("Las Plagas")
                .nivelPeligro(2)
                .puntoDebilFisico("Cabeza")
                .estadoActual("En libertad")
                .ultimaUbicacionReportada("Pueblo")
                .posibleOrigenUniversidad("Laboratorio de anatomía")
                .build());


        this.bows.add(Bow.builder()
                .id(6L)
                .nombreEspecimen("Hunter-3")
                .virusBase("G-Virus")
                .nivelPeligro(4)
                .puntoDebilFisico("Pierna")
                .estadoActual("Eliminado")
                .ultimaUbicacionReportada("Mansión")
                .posibleOrigenUniversidad("Laboratorio de desechos biologicos")
                .build());

        this.bows.add(Bow.builder()
                .id(7L)
                .nombreEspecimen("Licker-2")
                .virusBase("Cadou")
                .nivelPeligro(3)
                .puntoDebilFisico("Corazón")
                .estadoActual("Contenido")
                .ultimaUbicacionReportada("Comisaría")
                .posibleOrigenUniversidad("Edificio de laboratorios")
                .build());
    }

    public List<Bow> getBows() {
        return bows;
    }
}