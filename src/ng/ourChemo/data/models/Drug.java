package ng.ourChemo.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.YearMonth;

@Data
@Document
public class Drug {
    @Id
    private long id;
    private String name;
    private String brand;
    private YearMonth expiryDate;
    private int quantity;
}
