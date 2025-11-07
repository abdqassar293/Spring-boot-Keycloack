package org.mycare.adminportalservice.repository;

import lombok.AllArgsConstructor;
import org.mycare.adminportalservice.DAO.AccountDAO;
import org.mycare.adminportalservice.domain.Account;
import org.springframework.stereotype.Repository;

import java.util.List;

@AllArgsConstructor
@Repository
public class AccountRepositoryImpl implements AccountRepository {
    private AccountDAO accountDAO;
    @Override
    public List<Account> findAll() {
        return accountDAO.findAll();
    }
}
