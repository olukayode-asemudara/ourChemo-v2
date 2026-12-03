package ng.ourChemo.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DeleteMedicineResponse {
    private long id;
    private String brandName;
    private String message;
}
