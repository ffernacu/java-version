package pe.ffernacu.pattern_matching;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class Main {

    private static final Logger log = LoggerFactory.getLogger(pe.ffernacu.record.Main.class);

    public static void main(String[] args){
        obtenerComisionPagos();
    }

    public static void obtenerComisionPagos(){
        List<TipoPago> pagos = List.of(
                new PagoCredito(500.0),
                new PagoDebito(500.0)
        );
        //forEach  recive un consumer que devuelve resultado void con efecto secundario
        // y termina la ejecucion
        pagos.forEach(tipoPago -> log.info("comision: {}", calcularComision(tipoPago)));
    }

    public static double calcularComision(TipoPago tipoPago){
        double comision = 0.0;
        if(tipoPago instanceof PagoCredito){
            comision = ((PagoCredito) tipoPago).monto * 0.5/100;
        } else if (tipoPago instanceof PagoDebito) {
            comision = ((PagoDebito) tipoPago).monto * 0.6/100;
        }
        return comision;
    }

    private record PagoCredito(double monto) implements TipoPago {}

    private record PagoDebito(double monto) implements TipoPago {}

    public sealed interface TipoPago permits PagoCredito, PagoDebito{}
}
