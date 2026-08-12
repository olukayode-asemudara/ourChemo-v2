package ng.ourChemo.dtos.responses;

import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class LogoutUserResponse {
    private String username;
    private String message;
    private boolean success;
}