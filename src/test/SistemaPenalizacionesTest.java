package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SistemaPenalizacionesTest {

    @Test
    void cp01_valorLimiteCeroDias() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionEstandar());
        assertEquals(0.0, gestor.evaluarSancion(0), "Con 0 días de retraso la multa debe ser 0.0");
    }

    @Test
    void cp02_escenarioCorrectoSocioEstandar() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionEstandar());
        assertEquals(200.0, gestor.evaluarSancion(4), "4 días estándar deben cobrar $200.0");
    }

    @Test
    void cp03_valorLimiteGraciaDocente() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionDocente());
        assertEquals(0.0, gestor.evaluarSancion(3), "Hasta 3 días de gracia el docente no paga multa");
    }

    @Test
    void cp04_datoInvalidoDiasNegativos() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionEspecial());
        assertEquals(0.0, gestor.evaluarSancion(-3), "Días negativos no deben generar cobros");
    }

    @Test
    void cp05_integracionEstadoNuloYCambioDinamico() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        
        // 1. Validar que lance excepción controlada si no hay estrategia asignada
        assertThrows(IllegalStateException.class, () -> gestor.evaluarSancion(2));

        // 2. Validar cambio dinámico entre estrategias en tiempo de ejecución
        gestor.setEstrategia(new PenalizacionDocente());
        assertEquals(60.0, gestor.evaluarSancion(5)); // (5-3) * 30 = 60

        gestor.setEstrategia(new PenalizacionEspecial());
        assertEquals(200.0, gestor.evaluarSancion(2)); // 2 * 100 = 200
    }
}
