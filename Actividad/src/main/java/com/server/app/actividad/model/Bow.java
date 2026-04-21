package com.server.app.actividad.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Bow {
    private Long id;
    private String nombreEspecimen;
    private String virusBase;
    private int nivelPeligro;
    private String puntoDebilFisico;
    private String estadoActual;
    private String ultimaUbicacionReportada;
    private String posibleOrigenUniversidad;
}