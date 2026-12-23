package com.edutech.progressive.service.impl;

import com.edutech.progressive.dao.AccountDAO;
import com.edutech.progressive.entity.Accounts;
import java.sql.SQLException;
import java.util.Collections;
import java.util.List;

public class AccountServiceImpl {

    private AccountDAO accountDAO;

    // Accepts the interface type, allowing for easier testing
    public AccountServiceImpl(AccountDAO accountDAO) {
        this.accountDAO = accountDAO;
    }

    public List<Accounts> getAllAccounts() throws SQLException {
        return accountDAO.getAllAccounts();
    }

    public int addAccount(Accounts accounts) throws SQLException {
        return accountDAO.addAccount(accounts);
    }

    public List<Accounts> getAllAccountsSortedByBalance() throws SQLException {
        List<Accounts> accounts = accountDAO.getAllAccounts();
        if (accounts != null) {
            Collections.sort(accounts);
        }
        return accounts;
    }

    public Accounts getAccountById(int accountId) throws SQLException {
        return accountDAO.getAccountById(accountId);
    }

    public void updateAccount(Accounts accounts) throws SQLException {
        accountDAO.updateAccount(accounts);
    }

    public void deleteAccount(int accountId) throws SQLException {
        accountDAO.deleteAccount(accountId);
    }
}