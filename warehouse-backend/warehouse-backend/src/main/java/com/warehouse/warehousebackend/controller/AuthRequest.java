@Data
public class AuthRequest {
    private String username;
    private String password;
}

@AllArgsConstructor
@Getter
public class AuthResponse {
    private String token;
}