package org.mycare.adminportalservice.config.security;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.lang.NonNull;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class JWTAuthConverter implements Converter<Jwt, AbstractAuthenticationToken> {

    private final JwtGrantedAuthoritiesConverter jwtGrantedAuthoritiesConverter=new JwtGrantedAuthoritiesConverter();

    @Override
    public AbstractAuthenticationToken convert(@NonNull Jwt jwt) {
        var authorities = Stream.concat(
                jwtGrantedAuthoritiesConverter.convert(jwt).stream(),
                extractResourceRoles(jwt).stream()
        ).collect(Collectors.toSet());
        return new JwtAuthenticationToken(
                jwt,
                authorities,
                getPrincipleClaimName(jwt)
        );
    }

    private Collection<?extends GrantedAuthority> extractResourceRoles(Jwt jwt){
        Map<String, Object> resourceAccess;
        Map<String, Object> resource;
        Collection<String> resourceRoles;
        if (jwt.getClaim("resource_access") != null) {
            resourceAccess = (Map<String, Object>) jwt.getClaim("resource_access");
            if (resourceAccess.get("test_client") != null) {
                resource = (Map<String, Object>) resourceAccess.get("test_client");
                resourceRoles = (Collection<String>) resource.get("roles");
                return resourceRoles
                        .stream()
                        .map(
                                (role)->new SimpleGrantedAuthority("ROLE_"+role))
                        .collect(Collectors.toSet()
                        );
            }else{
                return Set.of();
            }
        }else{
            return Set.of();
        }
    }
    private String getPrincipleClaimName(Jwt jwt){
        return jwt.getClaim("preferred_username").toString();
    }
}
