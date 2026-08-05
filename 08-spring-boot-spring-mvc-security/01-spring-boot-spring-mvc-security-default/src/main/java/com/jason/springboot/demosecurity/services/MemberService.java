package com.jason.springboot.demosecurity.services;

import com.jason.springboot.demosecurity.user.WebUser;

public interface MemberService {
    void addUser(WebUser webUser) throws Exception;
}
