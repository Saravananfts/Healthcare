package com.HealthCare.security.jwt;

import java.io.IOException;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationCredentialsNotFoundException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import com.HealthCare.repository.ScanCentersRepository;
import com.HealthCare.repository.HospitalsRepository;
import com.HealthCare.security.service.UserDetailsServiceImpl;

public class AuthTokenFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtils jwtUtils;

    @Autowired
    private UserDetailsServiceImpl userDetailsService;
    
    @Autowired
    private ScanCentersRepository screpo;

    @Autowired
    private HospitalsRepository hrepo;

    // Inject your entry point component directly
    @Autowired
    private AuthEntryPointJwt unauthorizedHandler;
            
    private static final Logger logger = LoggerFactory.getLogger(AuthTokenFilter.class);

//    @Override 
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//            throws ServletException, IOException {
//        try {
//            String jwt = parseJwt(request);
//            if (jwt != null && jwtUtils.validateJwtToken(jwt)) {
//                String username = jwtUtils.getUserNameFromJwtToken(jwt);				
//                
//                // Real-time check to see if the scan center has been deleted or deactivated
//                Integer scanCenterActive = null;
//                try {
//                    scanCenterActive = screpo.findScanCenterActiveFlagByUsername(username);
//                } catch(Exception ex) {
//                    logger.error("DB error checking center status for user {}: {}", username, ex.getMessage());
//                    scanCenterActive = null;
//                }
//
//                if (scanCenterActive != null && scanCenterActive == 0) {
//                    unauthorizedHandler.commence(request,response,                                                  
//                        new AuthenticationCredentialsNotFoundException("Your scan center has been deactivated or deleted.")
//                    );
//                    return; // Drops the pipeline connection instantly
//                }
//
//                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
//                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
//                        userDetails, null, userDetails.getAuthorities());
//                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//
//                SecurityContextHolder.getContext().setAuthentication(authentication);
//            }
//        } catch (Exception e) {
//            logger.error("Cannot set user authentication: {}", e);
//        }
//
//        filterChain.doFilter(request, response);
//    }

    
    @Override 
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {       
        try {
            String jwt = parseJwt(request);
            if (jwt != null && jwtUtils.validateJwtToken(jwt)) {
                String username = jwtUtils.getUserNameFromJwtToken(jwt);              

                Integer scanCenterActive = null;
                try {
                    scanCenterActive = screpo.findScanCenterActiveFlagByUsername(username);                   
                } catch(Exception ex) {                   
                }
                if (scanCenterActive != null && scanCenterActive == 0) {                   
                    unauthorizedHandler.commence(request, response,
                        new AuthenticationCredentialsNotFoundException("Your scan center has been deactivated or deleted.")
                    );
                    return;
                }

                Integer hospitalActive = null;
                try {
                    hospitalActive = hrepo.findHospitalActiveFlagByUsername(username);                   
                } catch(Exception ex) {
                    logger.error("DB error checking hospital status for user {}: {}", username, ex.getMessage(), ex);
                }
                if (hospitalActive != null && hospitalActive == 0) {                
                    unauthorizedHandler.commence(request, response,
                        new AuthenticationCredentialsNotFoundException("Your hospital has been deactivated or deleted.")
                    );
                    return;
                }
                UserDetails userDetails = userDetailsService.loadUserByUsername(username);
                UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                        userDetails, null, userDetails.getAuthorities());
                authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            logger.error("Cannot set user authentication: {}", e);
        }
        filterChain.doFilter(request, response);
    }
    
    private String parseJwt(HttpServletRequest request) {
        String headerAuth = request.getHeader("Authorization");

        if (StringUtils.hasText(headerAuth) && headerAuth.startsWith("Bearer ")) {
            return headerAuth.substring(7, headerAuth.length());
        }
        return null;
    }
}
