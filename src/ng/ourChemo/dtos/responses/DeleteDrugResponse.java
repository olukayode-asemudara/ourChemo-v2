package ng.ourChemo.dtos.responses;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class DeleteDrugResponse {
    private String name;
    private String brand;
}
