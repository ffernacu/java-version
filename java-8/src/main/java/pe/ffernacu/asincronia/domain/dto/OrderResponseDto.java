package pe.ffernacu.asincronia.domain.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

import java.util.List;

@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderResponseDto {
    private String orderId;
    private String customerName;
    private List<String> products;
    private String status;
    private Double totalAmount;
}
