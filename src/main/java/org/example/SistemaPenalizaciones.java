package org.example;

import java.util.Map;

// 1. Interfaz Strategy
interface EstrategiaPenalizacion {
    double calcularMulta(int diasRetraso);
}

// 2. Estrategia Estándar (Sin números mágicos)
class PenalizacionEstandar implements EstrategiaPenalizacion {
    private static final double TARIFA_DIARIA_ESTANDAR = 50.0;

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * TARIFA_DIARIA_ESTANDAR : 0.0;
    }
}

// 3. Estrategia Docente (Con constantes simbólicas)
class PenalizacionDocente implements EstrategiaPenalizacion {
    private static final int DIAS_GRACIA = 3;
    private static final double TARIFA_DIARIA_DOCENTE = 30.0;

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > DIAS_GRACIA) ? (diasRetraso - DIAS_GRACIA) * TARIFA_DIARIA_DOCENTE : 0.0;
    }
}

// 4. Estrategia Material Especial
class PenalizacionEspecial implements EstrategiaPenalizacion {
    private static final double TARIFA_DIARIA_ESPECIAL = 100.0;

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * TARIFA_DIARIA_ESPECIAL : 0.0;
    }
}

// 5. Estrategia Investigador (7 días de gracia, luego $20 por día)
class PenalizacionInvestigador implements EstrategiaPenalizacion {
    private static final int DIAS_GRACIA_INV = 7;
    private static final double TARIFA_DIARIA_INV = 20.0;

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > DIAS_GRACIA_INV) ? (diasRetraso - DIAS_GRACIA_INV) * TARIFA_DIARIA_INV : 0.0;
    }
}

// 6. Estrategia Becario (Tarifa social reducida a $25 por día)
class PenalizacionBecario implements EstrategiaPenalizacion {
    private static final double TARIFA_DIARIA_BECARIO = 25.0;

    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * TARIFA_DIARIA_BECARIO : 0.0;
    }
}

// 7. Factory Method OPTIMIZADO (Caché de instancias / Flyweight)
class FabricaEstrategiaPenalizacion {
    private static final Map<String, EstrategiaPenalizacion> CACHE_ESTRATEGIAS = Map.of(
        "ESTANDAR", new PenalizacionEstandar(),
        "DOCENTE", new PenalizacionDocente(),
        "ESPECIAL", new PenalizacionEspecial(),
        "INVESTIGADOR", new PenalizacionInvestigador(),
        "BECARIO", new PenalizacionBecario()
    );

    public static EstrategiaPenalizacion obtenerEstrategia(String tipoPerfil) {
        if (tipoPerfil == null || tipoPerfil.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de perfil no puede ser nulo o vacío.");
        }
        EstrategiaPenalizacion estrategia = CACHE_ESTRATEGIAS.get(tipoPerfil.toUpperCase());
        if (estrategia == null) {
            throw new IllegalArgumentException("Tipo de perfil no soportado: " + tipoPerfil);
        }
        return estrategia;
    }
}

// 8. Clase Contexto Evolucionada
public class SistemaPenalizaciones {
    private EstrategiaPenalizacion estrategia;

    public void setEstrategia(EstrategiaPenalizacion estrategia) {
        this.estrategia = estrategia;
    }

    public void configurarPorPerfil(String tipoPerfil) {
        this.estrategia = FabricaEstrategiaPenalizacion.obtenerEstrategia(tipoPerfil);
    }

    public double evaluarSancion(int diasRetraso) {
        if (this.estrategia == null) {
            throw new IllegalStateException("Error: Debe asignar una estrategia de penalización antes de evaluar.");
        }
        return estrategia.calcularMulta(diasRetraso);
    }
}



