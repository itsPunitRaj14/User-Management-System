package com.punit.fullstack.usermgmt.service;

import com.punit.fullstack.usermgmt.entity.User;

import java.util.List;

public interface UserService {

    User create(User user);

    List<User> getAll();

    User getById(Long id);

    User update( Long id,User user);

    void delete(Long id);
}
