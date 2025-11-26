package daw.es.apiresthoteles.DTO;

import lombok.Data;

@Data
public class AuthRequest {
    private String username;
    private String password;
}