package com.jason.aopdemo.dao;

import com.jason.aopdemo.Account;

import java.util.List;

public interface AccountDAO {
    List<Account> findAccounts(boolean tripWire);

    List<Account> findAccounts();

    boolean addAccount(Account account, boolean vipFlag);

    boolean doWork();

    public String getName();

    public void setName(String name);

    public String getServiceCode();

    public void setServiceCode(String serviceCode);
}
