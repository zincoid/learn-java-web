package com.zincoid.service.impl;

import com.zincoid.dao.UserDao;
import com.zincoid.pojo.User;
import com.zincoid.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl2 implements UserService
{
    // private final UserDao userDao = new UserDaoImpl();  // 耦合
    private final UserDao userDao;

    @Override
    public List<User> list() {
        return userDao.list();
    }
}
