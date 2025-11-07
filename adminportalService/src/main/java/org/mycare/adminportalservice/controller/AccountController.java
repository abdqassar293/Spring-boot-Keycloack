package org.mycare.adminportalservice.controller;

import lombok.AllArgsConstructor;
import org.mycare.adminportalservice.DAO.AccountDAO;
import org.mycare.adminportalservice.DTO.CreateAccountDTO;
import org.mycare.adminportalservice.DTO.CreateKeyUserDTO;
import org.mycare.adminportalservice.config.security.KeycloakService;
import org.mycare.adminportalservice.domain.Account;
import org.mycare.adminportalservice.service.AccountService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.List;

@AllArgsConstructor
@RestController
public class AccountController {

    private final AccountDAO accountDAO;

    private final AccountService accountService;

    private final KeycloakService keycloakUserService;

    @PostMapping("/addAccount")
    public Mono<ResponseEntity<Void>> createUser(@RequestBody CreateAccountDTO userRepresentation) {
        return accountService.addAccount(userRepresentation);
    }

    @GetMapping("/findAllAccounts")
    @PreAuthorize("hasRole('ROLE_client_super_admin')")
    public List<Account> getAll() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/gg")
    public String gg() {
        return "gg";
    }

    /*@PostMapping("/{username}/roles/{roleName}")
    public Mono<ResponseEntity<Void>> addRoleToUser(@PathVariable String username, @PathVariable String roleName) {
        return keycloakUserService.addRoleToUser(username, roleName);
    }*/

}
