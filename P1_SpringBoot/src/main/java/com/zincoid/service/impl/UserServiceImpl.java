package com.zincoid.service.impl;

import com.zincoid.dao.UserDao;
import com.zincoid.pojo.User;
import com.zincoid.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Primary  // 指定默认实现防止同类型注入冲突
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService
{
    private final UserDao userDao;
    // private final UserDao userDao = new UserDaoImpl();  // 耦合

    @Override
    public List<User> list() {
        return userDao.list();
    }
}
