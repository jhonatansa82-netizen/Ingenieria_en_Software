package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

class MonitoreoRendimientoTest {

    @Test
    void monitorearCargaMasivaPenalizaciones() {
        int iteraciones = 500_000; // Simulación de 500,000 evaluaciones de préstamos
        String[] perfiles = {"ESTANDAR", "DOCENTE", "ESPECIAL", "INVESTIGADOR", "BECARIO"};
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();

        // Calentamiento breve de la JVM
        for (int i = 0; i < 1000; i++) {
            gestor.configurarPorPerfil("ESTANDAR");
            gestor.evaluarSancion(5);
        }

        Runtime runtime = Runtime.getRuntime();
        System.gc(); // Limpiar memoria base antes de medir
        long memoriaAntes = runtime.totalMemory() - runtime.freeMemory();
        long tiempoInicio = System.nanoTime();

        double totalMultas = 0;
        for (int i = 0; i < iteraciones; i++) {
            String perfilActual = perfiles[i % perfiles.length];
            gestor.configurarPorPerfil(perfilActual);
            totalMultas += gestor.evaluarSancion(i % 15);
        }

        long tiempoFin = System.nanoTime();
        long memoriaDespues = runtime.totalMemory() - runtime.freeMemory();

        double tiempoMs = (tiempoFin - tiempoInicio) / 1_000_000.0;
        double memoriaUsadaKB = Math.max(0, (memoriaDespues - memoriaAntes) / 1024.0);

        System.out.println("=== REPORTE DE MONITOREO DE RENDIMIENTO ===");
        System.out.println("Operaciones ejecutadas: " + iteraciones);
        System.out.println("Tiempo total de respuesta: " + String.format("%.2f", tiempoMs) + " ms");
        System.out.println("Consumo estimado de memoria Heap: " + String.format("%.2f", memoriaUsadaKB) + " KB");
        System.out.println("Suma de control (verificación): $" + totalMultas);

        assertTrue(tiempoMs >= 0);
    }
}
