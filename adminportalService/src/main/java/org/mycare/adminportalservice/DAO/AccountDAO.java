package org.mycare.adminportalservice.DAO;

import org.mycare.adminportalservice.domain.Account;

import java.util.List;
import java.util.Optional;

public interface AccountDAO {
    List<Account> findAll();
    Optional<Account> findByMsisdn(String id);
    Optional<Account> findByEmail(String email);
    void save(Account account);
    void delete(Account account);

}
