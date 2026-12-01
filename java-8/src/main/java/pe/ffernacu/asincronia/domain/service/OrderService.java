package pe.ffernacu.asincronia.domain.service;

import java.util.List;

public interface OrderService {
    String generarNumeroOrden(String customerId);
    Double calcularCostoTotal(List<String> products);
    String consultarEstadoOrden(String orderId);
    String consultarCliente(String customerId);
    List<String> consultarProductos(String userId);

}
