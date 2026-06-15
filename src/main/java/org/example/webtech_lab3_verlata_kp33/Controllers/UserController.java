package org.example.webtech_lab3_verlata_kp33.Controllers;

import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.RSASSAVerifier;
import com.nimbusds.jwt.SignedJWT;
import com.nimbusds.jose.jwk.*;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URL;
import java.util.*;

@RestController
public class UserController {

    @GetMapping("/user-info")
    public ResponseEntity<?> userInfo(
            @CookieValue(value = "access_token", required = false) String token
    ) {
        if (token == null) {
            return ResponseEntity.status(401).body("No token");
        }

        try {
            SignedJWT jwt = SignedJWT.parse(token);
            JWKSet jwkSet = JWKSet.load(new URL("https://localhost:8443/.well-known/jwks"));
            RSAKey rsaKey = (RSAKey) jwkSet.getKeys().get(0);

            JWSVerifier verifier = new RSASSAVerifier(rsaKey);

            if (!jwt.verify(verifier)) {
                return ResponseEntity.status(401).body("Invalid token");
            }

            Map<String, Object> claims = jwt.getJWTClaimsSet().toJSONObject();

            Map<String, Object> result = new HashMap<>();
            result.put("userId", claims.get("sub"));
            result.put("username", claims.get("name"));

            return ResponseEntity.ok(result);

        } catch (Exception e) {
            return ResponseEntity.status(401).body("Invalid token");
        }
    }
}