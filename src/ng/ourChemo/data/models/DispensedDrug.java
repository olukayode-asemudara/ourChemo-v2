package ng.ourChemo.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class DispensedDrug {
    @Id
    private Double totalPrice;
    private Drug drug;
    private int quantity;
    private long id;
}
