package com.zincoid.controller;

import com.zincoid.pojo.User;
import com.zincoid.service.UserService;
import jakarta.annotation.Resource;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController  // @Controller + @ResponseBody 将返回值作为响应体数据响应(转为json)
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController
{
    private final UserService userService;
    // private final UserService userService = new UserServiceImpl();  // 耦合

    // @Qualifier("userServiceImpl")  // 指定bean名防止注入冲突
    // @Autowired
    // private UserService userService;

    // @Resource(name = "userServiceImpl")  // 指定bean名防止注入冲突
    // private UserService userService;

    @RequestMapping("/list")
    public List<User> list() {
        System.out.println("================== USER LIST ==================");
        System.out.println("Listing users...");
        List<User> list = userService.list();
        System.out.println("Users: " + list);
        System.out.println("===============================================");
        return list;
    }

    // @RequestMapping("/list")
    // public List<User> list() {
    //     System.out.println("================== USER LIST ==================");
    //     System.out.println("Listing users...");
    //     List<User> list;
    //     try (InputStream in = this.getClass().getClassLoader().getResourceAsStream("user.txt")) {
    //         ArrayList<String> lines = IoUtil.readLines(in, StandardCharsets.UTF_8, new ArrayList<>());
    //         list = lines.stream().map(line -> {
    //             String[] parts = line.split(",");
    //             User user = new User();
    //             user.setId(Integer.parseInt(parts[0]));
    //             user.setName(parts[1]);
    //             user.setGender(parts[2]);
    //             user.setAge(Integer.parseInt(parts[3]));
    //             return user;
    //         }).toList();
    //     } catch (Exception e) {
    //         throw new RuntimeException(e);
    //     }
    //     System.out.println("Users: " + list);
    //     System.out.println("===============================================");
    //     return list;
    // }
}
