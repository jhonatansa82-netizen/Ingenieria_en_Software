package org.example;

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

// 5. NUEVA MEJORA EVOLUTIVA: Factory Method para desacoplar la creación
class FabricaEstrategiaPenalizacion {
    public static EstrategiaPenalizacion obtenerEstrategia(String tipoPerfil) {
        if (tipoPerfil == null || tipoPerfil.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de perfil no puede ser nulo o vacío.");
        }
        switch (tipoPerfil.toUpperCase()) {
            case "ESTANDAR":
                return new PenalizacionEstandar();
            case "DOCENTE":
                return new PenalizacionDocente();
            case "ESPECIAL":
                return new PenalizacionEspecial();
            default:
                throw new IllegalArgumentException("Tipo de perfil no soportado: " + tipoPerfil);
        }
    }
}

// 6. Clase Contexto Evolucionada
public class SistemaPenalizaciones {
    private EstrategiaPenalizacion estrategia;

    public void setEstrategia(EstrategiaPenalizacion estrategia) {
        this.estrategia = estrategia;
    }

    // Nuevo método sobrecargado que aprovecha la fábrica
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
