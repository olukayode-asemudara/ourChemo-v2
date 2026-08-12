package ng.ourChemo.dtos.responses;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class DeleteUserResponse {
    private String userName;
    private String fullName;
}
