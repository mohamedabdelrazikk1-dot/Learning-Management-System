package com.ROUTE.LMS_SERVICE.Security;

import com.ROUTE.LMS_SERVICE.Service.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
@AllArgsConstructor
public class JWTAuthFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private  final UserDetailsService userDetailsService;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {


  String header = request.getHeader("Authorization");
  if (header == null || !header.startsWith("Bearer ")|| SecurityContextHolder.getContext().getAuthentication()!=null) {

      filterChain.doFilter(request,response);
      return;
  }

  String token = header.substring(7);
  String email= jwtService.extractEmail(token);
        UserDetails user = userDetailsService.loadUserByUsername(email);
        if (user.getUsername().equals(email)&& user.isAccountNonLocked()) {
            UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(user, null, user.getAuthorities());
            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        filterChain.doFilter(request,response);


    }
}
