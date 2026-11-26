//Despues
// 1. Interfaz común (El contrato)
public interface EstrategiaPenalizacion {
    double calcularMulta(int diasRetraso);
}

// 2. Estrategia para Socios Estándar
public class PenalizacionEstandar implements EstrategiaPenalizacion {
    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * 50.0 : 0.0;
    }
}

// 3. Estrategia para Docentes (3 días de gracia)
public class PenalizacionDocente implements EstrategiaPenalizacion {
    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 3) ? (diasRetraso - 3) * 30.0 : 0.0;
    }
}

// 4. Estrategia para Material Especial (Tarifa doble)
public class PenalizacionEspecial implements EstrategiaPenalizacion {
    @Override
    public double calcularMulta(int diasRetraso) {
        return (diasRetraso > 0) ? diasRetraso * 100.0 : 0.0;
    }
}

// 5. Clase Contexto (Desacoplada y flexible)
public class GestorPenalizaciones {
    private EstrategiaPenalizacion estrategia;

    public void setEstrategia(EstrategiaPenalizacion estrategia) {
        this.estrategia = estrategia;
    }

    public double evaluarSancion(int diasRetraso) {
        return estrategia.calcularMulta(diasRetraso);
    }
}
if (this.estrategia == null)
