package ng.ourChemo.dtos.requests;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class UpdateUserRequest {
    private String username;
    private String newName;
    private String newUsername;
    private String newPassword;
}
