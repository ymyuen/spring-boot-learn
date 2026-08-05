package com.jason.springboot.demosecurity.dao;

import com.jason.springboot.demosecurity.entity.Member;
import jakarta.persistence.EntityManager;
import jakarta.persistence.OneToMany;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.logging.Level;
import java.util.logging.Logger;

@Repository
public class MemberDaoImpl implements MemberDao{

    private EntityManager entityManager;

    private Logger logger = Logger.getLogger(getClass().getName());

    @Autowired
    public MemberDaoImpl(EntityManager entityManager){ this.entityManager = entityManager;}

    @Override
    public Member findByUserId(String userId) {

        TypedQuery<Member> theQuery = entityManager.createQuery("from Member where userId=:uId and active=true", Member.class);
        theQuery.setParameter("uId", userId);

        Member member = null;
        try {
            member = theQuery.getSingleResult();
        } catch (Exception ex) {
            logger.log(Level.WARNING, ex.toString());
        }

        return member;
    }

    @Override
    public void save(Member theMember) {
        entityManager.merge(theMember);
    }
}
