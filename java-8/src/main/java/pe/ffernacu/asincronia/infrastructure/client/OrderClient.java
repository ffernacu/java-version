package pe.ffernacu.asincronia.infrastructure.client;

import org.springframework.stereotype.Service;
import pe.ffernacu.asincronia.domain.service.OrderService;

import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static pe.ffernacu.asincronia.domain.util.Util.simulateDelay;

@Service
public class OrderClient implements OrderService {

    @Override
    public String generarNumeroOrden(String customerId) {
        simulateDelay(1000); // Simula tarea lenta
        return UUID.randomUUID().toString();
    }

    @Override
    public Double calcularCostoTotal(List<String> products) {
        simulateDelay(1500); // Simula otra tarea lenta
        return 500.0;
    }

    @Override
    public String consultarEstadoOrden(String orderId) {
        simulateDelay(1000); // Simula tarea lenta
        return "Pendiente de Pago";
    }

    @Override
    public String consultarCliente(String userId) {
        simulateDelay(1000); // Simula tarea lenta
        return "Freddy";
    }

    @Override
    public List<String> consultarProductos(String userId) {
        simulateDelay(1000); // Simula tarea lenta
        return Arrays.asList("Chip", "Bateria", "Case");
    }
}
