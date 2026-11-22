//Antes
public class GestorPenalizaciones {
    public double evaluarSancion(String tipoUsuario, int diasRetraso) {
        if (diasRetraso <= 0) {
            return 0.0;
        }
        
        if (tipoUsuario.equals("ESTANDAR")) {
            return diasRetraso * 50.0;
        } else if (tipoUsuario.equals("DOCENTE")) {
            return (diasRetraso > 3) ? (diasRetraso - 3) * 30.0 : 0.0;
        } else if (tipoUsuario.equals("ESPECIAL")) {
            return diasRetraso * 100.0;
        }
        return 0.0;
    }
}
