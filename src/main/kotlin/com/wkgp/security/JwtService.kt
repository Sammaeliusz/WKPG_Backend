package com.wkgp.security

import io.jsonwebtoken.Jwts
import io.jsonwebtoken.security.Keys
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import java.nio.charset.StandardCharsets
import java.util.Date
import javax.crypto.SecretKey

/**
 * Jwt service
 *
 * @constructor Creates a new JwtService
 * @property secret
 * @property expirationMs the expiration ms
 */
@Service
class JwtService(
    @Value($$"${jwt.secret}") private val secret: String,
    @Value($$"${jwt.expiration-ms}") private val expirationMs: Long
) {
    private val signingKey: SecretKey = Keys.hmacShaKeyFor(secret.toByteArray(StandardCharsets.UTF_8))

    /**
     * Creates a new token
     *
     * @param playerId the player id
     * @param email
     * @return the string
     */
    fun generateToken(playerId: Int, email: String): String {
        val now = Date()
        val expiry = Date(now.time + expirationMs)

        return Jwts.builder()
            .subject(playerId.toString())
            .claim("email", email)
            .issuedAt(now)
            .expiration(expiry)
            .signWith(signingKey)
            .compact()
    }

    /**
     * Extract player id
     *
     * @param token
     * @return the int
     */
    fun extractPlayerId(token: String): Int? = runCatching {
        val claims = Jwts.parser()
            .verifyWith(signingKey)
            .build()
            .parseSignedClaims(token)
            .payload
        claims.subject.toInt()
    }.getOrNull()
}