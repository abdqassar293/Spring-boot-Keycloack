package org.mycare.adminportalservice.DAO;

import lombok.AllArgsConstructor;
import org.mycare.adminportalservice.domain.Account;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import javax.swing.text.html.Option;
import java.sql.ResultSet;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Component
public class AccountDAOImpl implements AccountDAO {
    private final JdbcTemplate jdbcTemplate;

    @Override
    public List<Account> findAll() {
        return jdbcTemplate.query("select * from account", (ResultSet rs, int rowNum) ->
                Account.builder()
                        .MSISDN(rs.getString("MSISDN"))
                        .firstName(rs.getString("first_name"))
                        .lastName(rs.getString("last_name"))
                        .email(rs.getString("email"))
                        .password(rs.getString("password"))
                        .locked(rs.getBoolean("locked"))
                        .type(rs.getString("type"))
                        .build());
    }

    @Override
    public Optional<Account> findByMsisdn(String id) {
        SqlRowSet rowSet = jdbcTemplate.queryForRowSet("select * from account where MSISDN=?", id);
        if (rowSet.next()) {
            return Optional.of(
                    Account.builder()
                            .MSISDN(rowSet.getString("MSISDN"))
                            .firstName(rowSet.getString("first_name"))
                            .lastName(rowSet.getString("last_name"))
                            .email(rowSet.getString("email"))
                            .password(rowSet.getString("password"))
                            .locked(rowSet.getBoolean("locked"))
                            .type(rowSet.getString("type"))
                            .build());
        }
        return Optional.empty();
    }


    @Override
    public Optional<Account> findByEmail(String email) {
        return null;
    }

    @Override
    public void save(Account account) {
        String sql = "INSERT INTO account (msisdn, email, password, first_name, last_name, locked, user_type)" +
                " VALUES (?, ?, ?, ?, ?, ?, ?)";

        jdbcTemplate.update(sql, account.getMSISDN(), account.getEmail(), account.getPassword(),
                account.getFirstName(), account.getLastName(), account.getLocked(), account.getType());
    }

    @Override
    public void delete(Account account) {
    }
}
