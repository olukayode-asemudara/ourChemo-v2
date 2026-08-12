package ng.ourChemo.dtos.requests;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class LoginUserRequest {
    @Id
    private String username;
    private String password;
}