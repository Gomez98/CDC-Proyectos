package gob.cdc.logservice.config;


import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

public class JwtVerifier {

    private final SecretKey key;
    private final String expectedIssuer;
    private final String expectedAudience;

    public JwtVerifier(String secret, String expectedIssuer, String expectedAudience) {
        this.key = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
        this.expectedIssuer = expectedIssuer;
        this.expectedAudience = expectedAudience;
    }

    public Claims validate(String jwt) throws JwtException {
        JwtParser parser = Jwts.parser()
                .verifyWith(key)
                //.requireIssuer(expectedIssuer)       // si aplica
                // .requireAudience(expectedAudience) // si tu token la tiene
                .build();
        Jws<Claims> jws = parser.parseSignedClaims(jwt);
        return jws.getPayload(); // valida firma y fechas (exp/nbf) automáticamente
    }


    public List<GrantedAuthority> extractAuthorities(Claims claims) {
        // intenta leer "roles", "role" o "scope" del JWT
        Object raw = claims.get("roles");
        if (raw == null) raw = claims.get("role");
        if (raw == null) raw = claims.get("scope");

        if (raw instanceof Collection<?> col) {
            return col.stream()
                    .map(Object::toString)
                    .map(this::toAuthority)
                    .toList();
        }
        if (raw instanceof String s) {
            return Arrays.stream(s.split("[,\\s]+"))
                    .filter(r -> !r.isBlank())
                    .map(this::toAuthority)
                    .toList();
        }
        return List.of(); // sin roles
    }

    private GrantedAuthority toAuthority(String r) {
        String role = r.startsWith("ROLE_") ? r : "ROLE_" + r;
        return new SimpleGrantedAuthority(role);
    }
}