package com.zincoid.dao.impl;

import cn.hutool.core.io.IoUtil;
import com.zincoid.dao.UserDao;
import com.zincoid.pojo.User;
import org.springframework.stereotype.Repository;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UserDaoImpl implements UserDao
{
    @Override
    public List<User> list() {
        try (InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt")) {
            ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8, new ArrayList<>());
            return lines.stream().map(line -> {
                String[] parts = line.split(",");
                User user = new User();
                user.setId(Integer.parseInt(parts[0]));
                user.setName(parts[1]);
                user.setGender(parts[2]);
                user.setAge(Integer.parseInt(parts[3]));
                return user;
            }).toList();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
