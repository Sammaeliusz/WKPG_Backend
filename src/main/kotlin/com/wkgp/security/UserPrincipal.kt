package com.wkgp.security

import org.springframework.security.core.GrantedAuthority

data class UserPrincipal(
    val id: Int,
    val authorities: Collection<GrantedAuthority>
)