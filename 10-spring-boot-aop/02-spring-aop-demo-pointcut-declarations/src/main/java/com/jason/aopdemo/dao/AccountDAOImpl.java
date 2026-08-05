package com.jason.aopdemo.dao;

import com.jason.aopdemo.Account;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class AccountDAOImpl implements  AccountDAO{

    private String name;

    private String serviceCode;

    public String getName() {
        System.out.println(getClass() + " in getName()");
        return name;
    }

    public void setName(String name) {
        System.out.println(getClass() + " in setName()");
        this.name = name;
    }

    public String getServiceCode() {
        System.out.println(getClass() + "in getServiceCode()");
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        System.out.println(getClass() + "in setServiceCode()");
        this.serviceCode = serviceCode;
    }

    @Override
    public List<Account> findAccounts(boolean tripWire) {
        // for academic purposes ... simulate an exception
        if (tripWire) throw new RuntimeException("No soup for you!!!");
        return this.findAccounts();
    }

    @Override
    public List<Account> findAccounts() {
        return  List.of(
                new Account("John", "Silver"),
                new Account("Madhu", "Platinum"),
                new Account( "Luca", "Gold")
        );
    }

    @Override
    public boolean addAccount(Account account, boolean vipFlag) {
        System.out.println(getClass() + ": DOING MY DB WORK: ADDING AN ACCOUNT");
        return false;
    }

    @Override
    public boolean doWork() {
        System.out.println(getClass() + " doWork()");
        return false;
    }
}
