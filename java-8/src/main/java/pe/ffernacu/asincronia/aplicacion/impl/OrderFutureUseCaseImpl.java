package pe.ffernacu.asincronia.aplicacion.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.ffernacu.asincronia.aplicacion.OrderFutureUseCase;
import pe.ffernacu.asincronia.domain.dto.OrderRequestDto;
import pe.ffernacu.asincronia.domain.dto.OrderResponseDto;
import pe.ffernacu.asincronia.domain.service.OrderService;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;

@Service
@RequiredArgsConstructor
public class OrderFutureUseCaseImpl implements OrderFutureUseCase {

    private final OrderService userService;

    private final Executor taskExecutor;

    @Override
    public CompletableFuture<OrderResponseDto> register(OrderRequestDto orderRequestDto){

        // Proceso 1: Se ejecuta de forma asíncrona en un hilo del pool
        CompletableFuture<String> validarNumeroOrder = CompletableFuture
                .supplyAsync(() -> userService.generarNumeroOrden(orderRequestDto.getCustomerId()));

        // Proceso 2: Se ejecuta en paralelo en otro hilo distinto
        CompletableFuture<Double> calcularCostoTotal = CompletableFuture
                .supplyAsync(() -> userService.calcularCostoTotal(orderRequestDto.getProducts()));

        // Combina ambos resultados cuando los dos hilos hayan terminado
        return validarNumeroOrder
                .thenCombine(calcularCostoTotal, (numeroOrder, costoTotal) ->
                        OrderResponseDto.builder()
                                .orderId(numeroOrder)
                                .totalAmount(costoTotal)
                                .build()
                );
    }

    @Override
    public CompletableFuture<OrderResponseDto> getReport(String orderId) {
        // 1. Lanzas los 3 servicios externos EN PARALELO usando tu pool controlado
        CompletableFuture<String> servicio1 = CompletableFuture
                .supplyAsync(() -> userService.consultarEstadoOrden(orderId), taskExecutor);

        CompletableFuture<String> servicio2 = CompletableFuture
                .supplyAsync(() -> userService.consultarCliente(orderId), taskExecutor);

        CompletableFuture<List<String>> servicio3 = CompletableFuture
                .supplyAsync(() -> userService.consultarProductos(orderId), taskExecutor);

        // 2. Esperas a que los 2 terminen y armas el DTO final
        return CompletableFuture.allOf(servicio1, servicio2, servicio3)
                .thenApply(v -> OrderResponseDto.builder()
                        .orderId(orderId)
                        .status(servicio1.join())// Ya terminó, no bloquea
                        .customerName(servicio2.join())       // Ya terminó, no bloquea
                        .products(servicio3.join())// Ya terminó, no bloquea
                        .totalAmount(500.0)
                        .build()
                );
    }

}
