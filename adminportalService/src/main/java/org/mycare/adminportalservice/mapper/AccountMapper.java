package org.mycare.adminportalservice.mapper;

import org.mycare.adminportalservice.DTO.CreateAccountDTO;
import org.mycare.adminportalservice.DTO.CreateKeyUserDTO;
import org.mycare.adminportalservice.DTO.CredentialDTO;
import org.mycare.adminportalservice.domain.Account;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class AccountMapper {

    public Account mapToAccount(CreateAccountDTO createAccountDTO) {
        return Account.builder()
                .MSISDN(createAccountDTO.getMSISDN())
                .firstName(createAccountDTO.getFirstName())
                .lastName(createAccountDTO.getLastName())
                .email(createAccountDTO.getEmail())
                .password(createAccountDTO.getPassword())
                .locked(createAccountDTO.getLocked())
                .type(createAccountDTO.getType())
                .build();
    }

    public CreateAccountDTO mapToCreateAccountDTO(Account account) {
        return CreateAccountDTO.builder()
                .MSISDN(account.getMSISDN())
                .firstName(account.getFirstName())
                .lastName(account.getLastName())
                .email(account.getEmail())
                .password(account.getPassword())
                .locked(account.getLocked())
                .type(account.getType())
                .build();
    }

    public CreateKeyUserDTO mapToCreateKeyUserDTO(CreateAccountDTO createAccountDTO) {
        return CreateKeyUserDTO.builder()
                .username(createAccountDTO.getMSISDN())
                .firstName(createAccountDTO.getFirstName())
                .lastName(createAccountDTO.getLastName())
                .email(createAccountDTO.getEmail())
                .enabled(true)
                .credentials(List.of(
                        CredentialDTO.builder()
                                .type("password")
                                .value(createAccountDTO.getPassword())
                                .temporary(false)
                                .build()
                ))
                .build();
    }
}
