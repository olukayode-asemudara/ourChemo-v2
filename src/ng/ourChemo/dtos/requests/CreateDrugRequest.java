package ng.ourChemo.dtos.requests;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.YearMonth;

@Data
@Document
public class CreateDrugRequest {
    private long id;
    private String name;
    private String brand;
    private YearMonth expiryDate;
    private int quantity;
}
