package ng.ourChemo.dtos.requests;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class DeleteUserRequest {
    private String userName;
    private String fullName;
}