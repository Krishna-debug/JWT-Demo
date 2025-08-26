package com.krishna.config;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.krishna.helper.JwtUtil;
import com.krishna.services.CustomUserDetails;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

	@Autowired
	private CustomUserDetails customUserDetail;

	@Autowired
	private JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {

		String requestToken = request.getHeader("Authorization");
		String userName = null;
		String jwtToken = null;

		if (requestToken != null && requestToken.startsWith("Bearer ")) {
			jwtToken = requestToken.substring(7);

			try {
				userName = jwtUtil.extractUsername(jwtToken);

			} catch (Exception e) {
				e.printStackTrace();
			}

			// Security
			if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
				UserDetails userDetail = customUserDetail.loadUserByUsername(userName);

				UsernamePasswordAuthenticationToken pass = new UsernamePasswordAuthenticationToken(jwtToken, null,
						userDetail.getAuthorities());

				pass.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

				SecurityContextHolder.getContext().setAuthentication(pass);

			} else {
				System.out.println("Token not validator");
			}
		}

		filterChain.doFilter(request, response);

	}

}
