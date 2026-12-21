// INTENTIONALLY INSECURE TRAINING SAMPLE — DO NOT USE IN PRODUCTION
@Component
public class JwtService {

    private static final String SECRET = "mysecret123";

    public String generateToken(String email) {
        return Jwts.builder()
                .subject(email)
                .signWith(Keys.hmacShaKeyFor(SECRET.getBytes()))
                .compact();
    }
}
