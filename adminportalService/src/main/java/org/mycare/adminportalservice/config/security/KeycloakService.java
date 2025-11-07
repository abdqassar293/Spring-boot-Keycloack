package org.mycare.adminportalservice.config.security;

import lombok.RequiredArgsConstructor;
import org.mycare.adminportalservice.DTO.CreateKeyUserDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.util.*;

@Service
@RequiredArgsConstructor
public class KeycloakService {

    private final WebClient webClient;


    @Value("${keycloak.server-url}")
    private String keycloakServerUrl;

    @Value("${keycloak.realm}")
    private String keycloakRealm;

    @Value("${keycloak.client-id}")
    private String keycloakClientId;

    @Value("${keycloak.client-secret}")
    private String keycloakClientSecret;

    @Value("${keycloak.admin-username}")
    private String adminUsername;

    @Value("${keycloak.admin-password}")
    private String adminPassword;

    /*private String getAccessToken() {
        return webClient.post()
                .uri(keycloakServerUrl + "/realms/Mycare_realm/protocol/openid-connect/token")
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_FORM_URLENCODED_VALUE)
                .body(BodyInserters.fromFormData("grant_type", "password")
                        .with("client_id", keycloakClientId)
                        .with("client_secret", keycloakClientSecret)
                        .with("username", adminUsername)
                        .with("password", adminPassword))
                .retrieve()
                .bodyToMono(Map.class)
                .map(response -> response.get("access_token").toString())
                .block();
    }*/

    public Mono<ResponseEntity<Void>> createUser(CreateKeyUserDTO userRepresentation,String type) {
        String accessToken = getTokenFromContext();

        return webClient.post()
                .uri(keycloakServerUrl + "/admin/realms/" + keycloakRealm + "/users")
                .header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken)
                .header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                .body(Mono.just(userRepresentation), CreateKeyUserDTO.class)
                .retrieve()
                .bodyToMono(Void.class)
                .then(Mono.defer(() -> addRoleToUser(userRepresentation.getUsername(),
                        Objects.nonNull(type) && Objects.equals(type, "admin") ? "client_admin" : "client_user",accessToken)));

    }

    public Mono<ResponseEntity<Void>> addRoleToUser(String username, String roleName,String accessToken) {
        return webClient.get().uri(keycloakServerUrl + "/admin/realms/" + keycloakRealm + "/users?username=" + username).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken).retrieve().bodyToMono(new ParameterizedTypeReference<List<Map<String, Object>>>() {
        }).flatMap(users -> {
            if (users.isEmpty()) {
                return Mono.error(new RuntimeException("User not found"));
            }
            String userId = users.get(0).get("id").toString();
            return webClient.get().uri(keycloakServerUrl + "/admin/realms/" + keycloakRealm + "/clients?clientId=" + keycloakClientId).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken).retrieve().bodyToMono(new ParameterizedTypeReference<List<Map<String, Object>>>() {
            }).flatMap(clients -> {
                if (clients.isEmpty()) {
                    return Mono.error(new RuntimeException("Client not found"));
                }
                String clientId = clients.get(0).get("id").toString();
                return webClient.get().uri(keycloakServerUrl + "/admin/realms/" + keycloakRealm + "/clients/" + clientId + "/roles").header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken).retrieve().bodyToMono(new ParameterizedTypeReference<List<Map<String, Object>>>() {
                }).flatMap(allRoles -> {
                    Map<String, Object> role = allRoles.stream().filter(r -> roleName.equals(r.get("name").toString())).findFirst().orElseThrow(() -> new RuntimeException("Role not found"));
                    Map<String, String> roleMapping = new HashMap<>();
                    roleMapping.put("id", role.get("id").toString());
                    roleMapping.put("name", role.get("name").toString());
                    return webClient.post().uri(keycloakServerUrl + "/admin/realms/" + keycloakRealm + "/users/" + userId + "/role-mappings/clients/" + clientId).header(HttpHeaders.AUTHORIZATION, "Bearer " + accessToken).header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE).body(Mono.just(Collections.singletonList(roleMapping)), new ParameterizedTypeReference<List<Map<String, String>>>() {
                    }).retrieve().toBodilessEntity();
                });
            });
        });
    }


    private String getTokenFromContext() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication instanceof OAuth2AuthenticationToken oauthToken) {
            return oauthToken.getPrincipal().getAttributes().get("access_token").toString();
        } else {
            JwtAuthenticationToken jwtToken = (JwtAuthenticationToken) authentication;
            return jwtToken.getToken().getTokenValue();
        }
    }
}