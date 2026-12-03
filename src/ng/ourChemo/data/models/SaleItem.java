package ng.ourChemo.data.models;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SaleItem {
    private long medicineId;
    private String brandName;
    private String genericName;
    private String strength;
    private String dosageForm;
    private int quantity;
    private BigDecimal unitPriceAtSale;
    private BigDecimal lineTotal;
}
