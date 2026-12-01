package pe.ffernacu.asincronia.domain.util;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Util {
    public static void simulateDelay(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("La tarea fue interrumpida", e);
        }
    }
}
