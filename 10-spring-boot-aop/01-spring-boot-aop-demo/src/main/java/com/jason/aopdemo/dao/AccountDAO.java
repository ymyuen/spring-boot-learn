package com.jason.aopdemo.dao;

import com.jason.aopdemo.Account;

public interface AccountDAO {

    boolean addAccount(Account account, boolean vipFlag);

    boolean doWork();
}
