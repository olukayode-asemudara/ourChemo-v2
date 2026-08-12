package ng.ourChemo.dtos.responses;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.YearMonth;

@Data
@Document
public class CreateDrugResponse {
    @Id
    private String id;
    private String name;
    private String brand;
    private YearMonth expiryDate;
    private int quantity;
}
