package ng.ourChemo.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateMedicineRequest {
    private long id;
    private String brandName;
    private String genericName;
    private String strength;
    private String dosageForm;
    private String manufacturerName;
    private String batchNumber;
    private LocalDate manufactureDate;
    private LocalDate expiryDate;
    private BigDecimal unitPrice;
    private int quantityInStock;
}
