package com.jason.springboot.demosecurity.dao;

import com.jason.springboot.demosecurity.entity.Member;

public interface MemberDao {

    Member findByUserId(String userId);

    void save(Member theMember);
}
