package com.project.trading.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.crypto.SecretKey;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

public class JwtTokenValidator extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {

        String jwt = request.getHeader(JwtConstant.JWT_HEADER);

        // 🔴 CORRECTION 1: check header before substring
        if (jwt == null || !jwt.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);   // 🔴 CORRECTION 2: continue request
            return;
        }

        jwt = jwt.substring(7);

        try {

            SecretKey key = Keys.hmacShaKeyFor(JwtConstant.SECRETE_KEY.getBytes());

            Claims claims = Jwts.parserBuilder()
                    .setSigningKey(key)
                    .build()
                    .parseClaimsJws(jwt)
                    .getBody();

            String email = String.valueOf(claims.get("email"));
            String authorities  = String.valueOf(claims.get("authorities"));

            List<GrantedAuthority> authorityList =
                    AuthorityUtils.commaSeparatedStringToAuthorityList(authorities);

            Authentication auth = new UsernamePasswordAuthenticationToken(
                    email,
                    null,
                    authorityList
            );

            SecurityContextHolder.getContext().setAuthentication(auth);

        }
        catch (Exception e){
            // 🔴 CORRECTION 3: DO NOT crash app
            System.out.println("Invalid token: " + e.getMessage());
        }

        // 🔴 CORRECTION 4: always continue filter chain
        filterChain.doFilter(request, response);
    }
}
