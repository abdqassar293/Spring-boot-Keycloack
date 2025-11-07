package org.mycare.adminportalservice.repository;

import org.mycare.adminportalservice.domain.Account;

import java.util.List;

public interface AccountRepository {
    List<Account> findAll();
}
