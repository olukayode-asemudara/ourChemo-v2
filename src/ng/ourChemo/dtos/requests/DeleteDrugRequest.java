package ng.ourChemo.dtos.requests;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class DeleteDrugRequest {
    private String name;
    private String brand;
}
