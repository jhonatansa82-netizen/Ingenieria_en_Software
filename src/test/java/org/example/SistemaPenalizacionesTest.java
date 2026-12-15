package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SistemaPenalizacionesTest {

    @Test
    void cp01_valorLimiteCeroDias() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionEstandar());
        assertEquals(0.0, gestor.evaluarSancion(0));
    }

    @Test
    void cp02_escenarioCorrectoSocioEstandar() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionEstandar());
        assertEquals(200.0, gestor.evaluarSancion(4));
    }

    @Test
    void cp03_valorLimiteGraciaDocente() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionDocente());
        assertEquals(0.0, gestor.evaluarSancion(3));
    }

    @Test
    void cp04_datoInvalidoDiasNegativos() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.setEstrategia(new PenalizacionEspecial());
        assertEquals(0.0, gestor.evaluarSancion(-3));
    }

    @Test
    void cp05_integracionEstadoNuloYCambioDinamico() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        assertThrows(IllegalStateException.class, () -> gestor.evaluarSancion(2));

        gestor.setEstrategia(new PenalizacionDocente());
        assertEquals(60.0, gestor.evaluarSancion(5));

        gestor.setEstrategia(new PenalizacionEspecial());
        assertEquals(200.0, gestor.evaluarSancion(2));
    }

    @Test
    void cp06_regresionMantenimientoEvolutivoFabrica() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        
        gestor.configurarPorPerfil("DOCENTE");
        assertEquals(30.0, gestor.evaluarSancion(4));

        assertThrows(IllegalArgumentException.class, () -> gestor.configurarPorPerfil("INVITADO"));
    }

        @Test
    void cp07_validacionAutomaticaCIPerfilInvestigador() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.configurarPorPerfil("INVESTIGADOR");
        assertEquals(0.0, gestor.evaluarSancion(7));  // Dentro de los 7 días de gracia
        assertEquals(40.0, gestor.evaluarSancion(9)); // 2 días excedentes * $20
    }

        @Test
    void cp08_gestionConfiguracionPerfilBecario() {
        SistemaPenalizaciones gestor = new SistemaPenalizaciones();
        gestor.configurarPorPerfil("BECARIO");
        assertEquals(100.0, gestor.evaluarSancion(4)); // 4 días * $25.0 = $100.0
    }

}

