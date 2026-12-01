package pe.ffernacu.asincronia.aplicacion;

import pe.ffernacu.asincronia.domain.dto.OrderRequestDto;
import pe.ffernacu.asincronia.domain.dto.OrderResponseDto;

import java.util.concurrent.CompletableFuture;

public interface OrderFutureUseCase {
    CompletableFuture<OrderResponseDto> register(OrderRequestDto orderRequestDto);
    CompletableFuture<OrderResponseDto> getReport(String orderId);
}
