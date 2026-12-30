
import java.math.BigDecimal;
import java.math.RoundingMode;

public class ConversorMoneda{

    public static BigDecimal convertirOrigenADestino(BigDecimal monto, BigDecimal tasa){
        validarDatos(monto, tasa);
        return monto.multiply(tasa);
    }

    public static BigDecimal convertirDestinoAOrigen(BigDecimal monto, BigDecimal tasa){
        validarDatos(monto, tasa);
        return monto.divide(tasa,2,RoundingMode.HALF_UP);
    }

    private static void validarDatos(BigDecimal monto , BigDecimal tasa){
        if(monto.compareTo(BigDecimal.ZERO) < 0 ){
            throw new IllegalArgumentException("El monto debe ser mayor o igual a cero");
        }else if (tasa.compareTo(BigDecimal.ZERO)<=0) {
            throw new IllegalArgumentException("La tasa debe ser mayor a cero");
        }
    }
}