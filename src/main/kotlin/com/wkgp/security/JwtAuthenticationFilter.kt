package com.wkgp.security

import jakarta.servlet.FilterChain
import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken
import org.springframework.security.core.authority.SimpleGrantedAuthority
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource
import org.springframework.stereotype.Component
import org.springframework.web.filter.OncePerRequestFilter

/**
 * Jwt authentication filter
 *
 * @constructor Creates a new JwtAuthenticationFilter
 * @property jwtService the jwt service
 */
@Component
class JwtAuthenticationFilter(
    private val jwtService: JwtService
) : OncePerRequestFilter() {

    override fun doFilterInternal(
        request: HttpServletRequest,
        response: HttpServletResponse,
        filterChain: FilterChain
    ) {
        try {
            val authHeader = request.getHeader("Authorization")
            println("DEBUG FILTER -> Request URI: ${request.requestURI}, Authorization Header: $authHeader")
            if (authHeader != null && authHeader.startsWith("Bearer ")) {
                val token = authHeader.substring(7)
                val playerId = jwtService.extractPlayerId(token)

                if (playerId != null && SecurityContextHolder.getContext().authentication == null) {
                    val authorities = listOf(SimpleGrantedAuthority("ROLE_USER"))

                    val principal = UserPrincipal(id = playerId, authorities = authorities)

                    val auth = UsernamePasswordAuthenticationToken(principal, null, authorities).apply {
                        details = WebAuthenticationDetailsSource().buildDetails(request)
                    }

                    val context = SecurityContextHolder.createEmptyContext()
                    context.authentication = auth
                    SecurityContextHolder.setContext(context)
                }
            }
        } catch (e: Exception) {
            logger.error("Cannot set user authentication: {}", e.message as Throwable?)
        }

        filterChain.doFilter(request, response)
    }
}