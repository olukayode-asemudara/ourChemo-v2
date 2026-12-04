package ng.ourChemo.data.models;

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
public class Sale {
    private long id;
    private LocalDateTime saleDateTime;
    private String processedByUsername;
    private String processedByName;
    private List<SaleItem> items = new ArrayList<>();
    private BigDecimal totalAmount;
}
