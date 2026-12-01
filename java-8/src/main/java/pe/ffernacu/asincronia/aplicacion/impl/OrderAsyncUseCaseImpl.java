package pe.ffernacu.asincronia.aplicacion.impl;

import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import pe.ffernacu.asincronia.aplicacion.OrderAsyncUseCase;
import pe.ffernacu.asincronia.domain.dto.OrderRequestDto;
import pe.ffernacu.asincronia.domain.dto.OrderResponseDto;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import static pe.ffernacu.asincronia.domain.util.Util.simulateDelay;

@Slf4j
@Service
public class OrderAsyncUseCaseImpl implements OrderAsyncUseCase {

    // Se recomienda declarar el pool como atributo de la clase para reutilizar hilos
    private final ExecutorService executor = Executors.newFixedThreadPool(2);

    @Async
    @Override
    public void uploadFile(OrderResponseDto responseDto){
        log.info("Ejecutando registro asíncrono en hilo: {}", Thread.currentThread().getName());

        try {
            // Simula una tarea pesada (ej. subir archivo a un storage)
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("Proceso terminado en segundo plano para: {}", responseDto);
    }

    @Override
    public void sendNotification(OrderResponseDto orderResponseDto) {
        log.info("Iniciando envío de notificaciones desde hilo: {}", Thread.currentThread().getName());

        // 1. Tarea en segundo plano para el Correo
        executor.submit(() -> {
            log.info("📧 Enviando CORREO en hilo: {}", Thread.currentThread().getName());
            simulateDelay(2000);
            log.info("📧 Correo enviado con éxito: {}", orderResponseDto.getStatus());
        });

        // 2. Tarea en segundo plano para el Celular (SMS/Push)
        executor.submit(() -> {
            log.info("📱 Enviando SMS/Push al CELULAR en hilo: {}", Thread.currentThread().getName());
            simulateDelay(1500);
            log.info("📱 Notificación celular enviada con éxito: {}", orderResponseDto.getStatus());
        });

        log.info("Tareas enviadas a segundo plano. El hilo principal queda libre.");
    }

}
