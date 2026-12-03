package ng.ourChemo.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleResponse {
    private long saleId;
    private LocalDateTime saleDateTime;
    private String processedByUsername;
    private String processedByName;
    private List<SaleItemResponse> items = new ArrayList<>();
    private BigDecimal totalAmount;
}
