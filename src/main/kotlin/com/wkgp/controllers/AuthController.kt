package com.wkgp.controllers

import com.wkgp.dataSources.PlayerRepository
import com.wkgp.dto.LoginRequest
import com.wkgp.dto.PlayerResponse
import com.wkgp.dto.RegisterRequest
import com.wkgp.model.Player
import com.wkgp.security.JwtService
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*
import org.springframework.web.server.ResponseStatusException

/**
 * Auth response
 * Data class — a value holder; `equals`, `hashCode`, `toString` and `copy` are generated.
 *
 * @constructor Creates a new AuthResponse
 * @property token
 * @property player
 */
data class AuthResponse(
    val token: String,
    val player: PlayerResponse
)

/**
 * Auth controller
 *
 * @constructor Creates a new AuthController
 * @property playerRepo the player repo
 * @property jwtService the jwt service
 */
@RestController
@RequestMapping("/auth")
class AuthController(
    private val playerRepo: PlayerRepository,
    private val jwtService: JwtService
) {
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
            /**
             * Adds new player
             *
             * @param req
             * @return the auth response
             * @throws ResponseStatusException
             */
    fun register(@RequestBody req: RegisterRequest): AuthResponse {
        val cleanEmail = req.email.trim()
        val cleanName = req.name.trim()

        if (playerRepo.findByEmailIgnoreCase(cleanEmail) != null) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Email already in use")
        }
        if (playerRepo.findByNameIgnoreCase(cleanName) != null) {
            throw ResponseStatusException(HttpStatus.CONFLICT, "Player name already in use")
        }

        val saved = playerRepo.save(
            Player(
                email = cleanEmail,
                name = cleanName,
                pin = req.pin,
                maxWeight = req.maxWeight,
                prefTime = req.prefTime
            )
        )
        val token = jwtService.generateToken(saved.id!!, saved.email)
        return AuthResponse(token = token, player = saved.toResponse())
    }

    @PostMapping("/login")
            /**
             * Login a player
             *
             * @property req Request with e-mail and pin number
             * @return Token with user lub HttpStatus.Unauthorized
             * @param req
             */
    fun login(@RequestBody req: LoginRequest): ResponseEntity<AuthResponse> {
        val player = playerRepo.findByEmailIgnoreCaseAndPin(req.email.trim(), req.pin)
            ?: return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()

        val token = jwtService.generateToken(player.id!!, player.email)
        return ResponseEntity.ok(AuthResponse(token = token, player = player.toResponse()))
    }

    private fun Player.toResponse() = PlayerResponse(
        id = id!!,
        email = email,
        name = name,
        maxWeight = maxWeight,
        prefTime = prefTime
    )
}