package com.zincoid;

import com.zincoid.mapper.UserMapper;
import com.zincoid.pojo.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.sql.*;

@SpringBootTest  // SpringBoot单元测试 - 运行时启动SpringBoot项目
class P2SqlAndMyBatisApplicationTests
{
    @Autowired
    private UserMapper userMapper;

    @Test
    void contextLoads() {
    }

    @Test
    void jdbcTest() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver");
        try (
                Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/learn_fast_api",
                        "root",
                        "root"
                )
        ) {
            PreparedStatement stmt = conn.prepareStatement("select * from user where username like ?");
            stmt.setString(1, "Zincoid");
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                System.out.println(rs.getInt(1) + " " + rs.getString(2) + " " + rs.getString(3));
            }
        }
    }

    @Test
    void mybatisTest() {
        System.out.println(userMapper.findAllByXml());
        // System.out.println(userMapper.findByUsernameAndPassword("Zincoid", "pwd1234"));
        // userMapper.insert(new User(null, "Mizuki", "123456", null, null));
        // userMapper.update(new User(1, "Zincoid", "pwd1234", null, null));
        // System.out.println(userMapper.deleteById(3));
        // userMapper.findAll().forEach(System.out::println);
    }

}
