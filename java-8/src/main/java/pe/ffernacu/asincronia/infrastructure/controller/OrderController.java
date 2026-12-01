package pe.ffernacu.asincronia.infrastructure.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pe.ffernacu.asincronia.aplicacion.OrderAsyncUseCase;
import pe.ffernacu.asincronia.aplicacion.OrderFutureUseCase;
import pe.ffernacu.asincronia.domain.dto.OrderRequestDto;
import pe.ffernacu.asincronia.domain.dto.OrderResponseDto;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderAsyncUseCase orderAsyncUseCase;

    private final OrderFutureUseCase orderFutureUseCase;

    @PostMapping("/registerFuture")
    public CompletableFuture<ResponseEntity<OrderResponseDto>> registerFuture(@RequestBody OrderRequestDto userDto){
        return orderFutureUseCase.register(userDto)
                .thenApply(ResponseEntity::ok);
    }

    @PostMapping("/generateFutureSummary")
    public CompletableFuture<ResponseEntity<OrderResponseDto>> generateFutureOrderSummary(@RequestBody OrderRequestDto userDto){
        return orderFutureUseCase.getReport(userDto.getOrderId())
                .thenApply(ResponseEntity::ok);
    }

    @PostMapping("/uploadAsyncFile")
    public ResponseEntity<Void> uploadAsyncFile(@RequestBody OrderResponseDto orderResponseDto){
        orderAsyncUseCase.uploadFile(orderResponseDto);
        return ResponseEntity.accepted().build();
    }

    @PostMapping("/sendAsyncNotification")
    public ResponseEntity<Void> sendAsyncNotification(@RequestBody OrderResponseDto orderResponseDto) {
        orderAsyncUseCase.sendNotification(orderResponseDto);
        return ResponseEntity.accepted().build();
    }

}
