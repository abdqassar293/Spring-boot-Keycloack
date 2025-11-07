package org.mycare.adminportalservice.service;

import lombok.AllArgsConstructor;
import org.mycare.adminportalservice.DAO.AccountDAO;
import org.mycare.adminportalservice.DTO.CreateAccountDTO;
import org.mycare.adminportalservice.DTO.CreateKeyUserDTO;
import org.mycare.adminportalservice.config.security.KeycloakService;
import org.mycare.adminportalservice.domain.Account;
import org.mycare.adminportalservice.mapper.AccountMapper;
import org.mycare.adminportalservice.repository.AccountRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountMapper accountMapper;
    private final KeycloakService keycloakUserService;
    private final AccountDAO accountDAO;
    private final AccountRepository accountRepository;
    @Override
    public Mono<ResponseEntity<Void>> addAccount(CreateAccountDTO account) {
        //saving account to database
        accountDAO.save(accountMapper.mapToAccount(account));
        //creating the user in keycloak
        CreateKeyUserDTO userRepresentation=accountMapper.mapToCreateKeyUserDTO(account);
        return keycloakUserService.createUser(userRepresentation,account.getType());
    }

    @Override
    public List<Account> getAllAccounts() {
        return accountRepository.findAll();
    }
}
