package ng.ourChemo.dtos.requests;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class UpdateDrugRequest {
    private String name;
    private String brand;
    private int quantity;
    private String newName;
    private String newBrand;
    private int newQuantity;
}
