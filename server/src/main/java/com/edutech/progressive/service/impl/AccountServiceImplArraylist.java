package com.edutech.progressive.service.impl;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.edutech.progressive.entity.Accounts;
public class AccountServiceImplArraylist {

    private static List<Accounts> accountsList = new ArrayList<>();

    public AccountServiceImplArraylist() {
    }

    public List<Accounts> getAllAccounts() {
        return accountsList;
    }

    public List<Accounts> getAllAccountsSortedByBalance() {
        List<Accounts> sortedList = new ArrayList<>(accountsList);
        Collections.sort(sortedList);
        return sortedList;
    }

    public int addAccount(Accounts accounts) {
        accountsList.add(accounts);
        return accountsList.size();
    }

    public void emptyArrayList() {
        accountsList = new ArrayList<>();
    }
}