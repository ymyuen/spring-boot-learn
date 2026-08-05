package com.jason.springboot.demosecurity.services;

import com.jason.springboot.demosecurity.dao.MemberDao;
import com.jason.springboot.demosecurity.dao.RoleDao;
import com.jason.springboot.demosecurity.entity.Member;
import com.jason.springboot.demosecurity.exception.UserExistingException;
import com.jason.springboot.demosecurity.user.WebUser;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MemberServiceImpl implements MemberService{

    private MemberDao memberDao;

    private RoleDao roleDao;

    private BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public MemberServiceImpl(MemberDao memberDao, RoleDao roleDao,BCryptPasswordEncoder passwordEncoder){
        this.memberDao = memberDao;
        this.passwordEncoder = passwordEncoder;
        this.roleDao = roleDao;
    }

    @Transactional
    @Override
    public void addUser(WebUser webUser) throws Exception {
        String userId = webUser.getUserName();
        Member member = memberDao.findByUserId(userId);
        if (member != null) {
            throw new UserExistingException(userId);
        }

        Member newMember = new Member();
        newMember.setUserId(userId);
        newMember.setPw(passwordEncoder.encode(webUser.getPassword()));
        newMember.setActive(true);
        newMember.setRoles(roleDao.findRolesByUserId(userId, "ROLE_EMPLOYEE"));

        memberDao.save(newMember);
    }
}
