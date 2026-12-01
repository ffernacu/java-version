package pe.ffernacu.asincronia.infrastructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import java.util.concurrent.Executor;

@EnableAsync
@Configuration
public class AsyncConfig {
    @Bean(name = "taskExecutor")
    public Executor taskExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        executor.setCorePoolSize(5);          // Hilos mínimos siempre activos
        executor.setMaxPoolSize(10);          // Hilos máximos permitidos bajo alta carga
        executor.setQueueCapacity(50);        // Tareas en cola antes de crear hilos extra
        executor.setThreadNamePrefix("async-worker-"); // Prefijo claro para tus logs
        executor.initialize();
        return executor;
    }
}
