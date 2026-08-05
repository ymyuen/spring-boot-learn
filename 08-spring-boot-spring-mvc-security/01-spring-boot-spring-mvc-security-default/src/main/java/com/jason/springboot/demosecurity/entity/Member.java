package com.jason.springboot.demosecurity.entity;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "members")
public class Member {

    @Id
    @Column(name = "user_id")
    private String userId;

    @Column(name = "pw")
    private String pw;

    @Column(name = "active")
    private Boolean active;

    @OneToMany(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name="user_id")
    private List<Role> roles;

    public Member() {
    }

    public Member(String userId, String pw, Boolean active) {
        this.userId = userId;
        this.pw = pw;
        this.active = active;
    }

    public Member(String userId, String pw, Boolean active, List<Role> roles) {
        this.userId = userId;
        this.pw = pw;
        this.active = active;
        this.roles = roles;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getPw() {
        return pw;
    }

    public void setPw(String pw) {
        this.pw = pw;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public List<Role> getRoles() {
        return roles;
    }

    public void setRoles(List<Role> roles) {
        this.roles = roles;
    }

    @Override
    public String toString() {
        return "Member{" +
                "userId='" + userId + '\'' +
                ", active=" + active +
                ", roles=" + roles +
                '}';
    }
}
