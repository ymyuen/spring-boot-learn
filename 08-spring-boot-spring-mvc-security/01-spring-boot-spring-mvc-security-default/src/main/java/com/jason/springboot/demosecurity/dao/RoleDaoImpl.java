package com.jason.springboot.demosecurity.dao;

import com.jason.springboot.demosecurity.entity.Role;
import com.jason.springboot.demosecurity.entity.RolePK;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

@Repository
public class RoleDaoImpl implements RoleDao {

    private EntityManager entityManager;

    private Logger logger = Logger.getLogger(getClass().getName());

    @Autowired
    public RoleDaoImpl(EntityManager entityManager) {this.entityManager = entityManager;}

    @Override
    public List<Role> findRolesByUserId(String userId, String defaultRoleName) {
        TypedQuery<Role> theQuery = entityManager.createQuery("from Role where rolePK.userId=:uId", Role.class);
        theQuery.setParameter("uId", userId);

        List<Role> roles = new ArrayList<Role>();
        try {
            roles.addAll(theQuery.getResultList());
        } catch (Exception ex) {
            logger.log(Level.WARNING, ex.toString());
        }

        if(roles.isEmpty() && !defaultRoleName.isEmpty()){
            roles.add(new Role(new RolePK(userId, defaultRoleName)));
        }
        return roles;
    }
}
