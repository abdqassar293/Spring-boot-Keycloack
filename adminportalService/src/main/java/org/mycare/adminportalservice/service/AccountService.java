package org.mycare.adminportalservice.service;

import org.mycare.adminportalservice.DTO.CreateAccountDTO;
import org.mycare.adminportalservice.domain.Account;
import org.springframework.http.ResponseEntity;
import reactor.core.publisher.Mono;

import java.util.List;

public interface AccountService {
    Mono<ResponseEntity<Void>> addAccount(CreateAccountDTO account);

    List<Account> getAllAccounts();
}
