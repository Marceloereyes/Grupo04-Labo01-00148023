package com.server.app.actividad;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.server.app.actividad.model.Bow;
import com.server.app.actividad.services.bowService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import java.util.List;


@SpringBootApplication
public class ActividadApplication {

    public static void main(String[] args) {
        SpringApplication.run(ActividadApplication.class, args);
    }

        @Bean
        public CommandLineRunner run(bowService bowService) {
            return args -> {
                System.out.println("=== PROTOCOLO DE CONTENCIÓN UMBRELLA ===");

                System.out.println("\n=== FILTRADO POR VIRUS BASE: T-Virus ===");
                imprimirReporte(bowService.filtrarPorVirusBase("T-Virus"));

                System.out.println("\n=== FILTRADO POR ESTADO ACTUAL: En libertad ===");
                imprimirReporte(bowService.filtrarPorEstadoActual("En libertad"));

                System.out.println("\n=== VIRUS ACTIVOS SIN REPETICIÓN ===");
                bowService.obtenerVirusActivosSinRepeticion()
                        .forEach(virus -> System.out.println("[S.T.A.R.S-REPORT] Virus activo: " + virus));
            };
        }

        private void imprimirReporte(List<Bow> bows) {
            bows.forEach(bow ->
                    System.out.println("[S.T.A.R.S-REPORT] Nombre: " + bow.getNombreEspecimen()
                            + " | Nivel de Peligro: " + bow.getNivelPeligro()
                            + " | Punto Débil: " + bow.getPuntoDebilFisico())
            );
        }
}
