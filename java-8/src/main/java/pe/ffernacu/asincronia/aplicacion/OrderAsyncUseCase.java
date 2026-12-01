package pe.ffernacu.asincronia.aplicacion;

import pe.ffernacu.asincronia.domain.dto.OrderResponseDto;

public interface OrderAsyncUseCase {
    void uploadFile(OrderResponseDto orderResponseDto);
    void sendNotification(OrderResponseDto orderResponseDto);
}
