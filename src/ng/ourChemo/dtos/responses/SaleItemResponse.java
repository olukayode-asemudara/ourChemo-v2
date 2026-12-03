package ng.ourChemo.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleItemResponse {
    private long medicineId;
    private String brandName;
    private String genericName;
    private String strength;
    private String dosageForm;
    private int quantity;
    private BigDecimal unitPriceAtSale;
    private BigDecimal lineTotal;
}
