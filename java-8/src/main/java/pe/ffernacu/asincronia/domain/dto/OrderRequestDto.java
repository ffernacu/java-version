package pe.ffernacu.asincronia.domain.dto;

import lombok.Data;

import java.util.List;


@Data
public class OrderRequestDto {
    private String orderId;
    private String customerId;
    private List<String> products;

}
