package com.itheima.mp.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.itheima.mp.domain.po.User;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class UserServiceTest {

    @Autowired
    private IUserService userService;

    //逐条插入 65432ms
    @Test
    public void testSaveOneByOne() {
        long begin = System.currentTimeMillis();
        for (int i = 1; i <= 10000; i++) {
            userService.save(buildUser(i));
        }
        long end = System.currentTimeMillis();
        System.out.println("耗时：" + (end - begin) + "ms");
    }

    //批量插入 8021ms
    @Test
    public void testSaveBatch() {
        long begin = System.currentTimeMillis();
        List<User> list = new ArrayList<>(1000);
        for (int i = 1; i <= 10000; i++) {
            list.add(buildUser(i));
            if (i % 1000 == 0) {
                userService.saveBatch(list);
                list.clear();
            }
        }
        long end = System.currentTimeMillis();
        System.out.println("耗时：" + (end - begin) + "ms");
    }

//    private User buildUser(int i) {
//        User user = new User();
//        user.setUsername("user_"+i);
//        user.setPassword("123");
//        user.setPhone("18688990011");
//        user.setBalance(200);
//        user.setInfo("{\"age\": 24, \"intro\": \"英文老师\", \"gender\": \"female\"}");
//        user.setCreateTime(LocalDateTime.now());
//        user.setUpdateTime(LocalDateTime.now());
//
//        return user;
//    }

    //测试分页
    @Test
    public void testQueryPage() {
        Page<User> page = userService.page(new Page<User>(2, 2));
        //总记录数
        System.out.println("总记录数：" + page.getTotal());
        //总页数
        System.out.println("总页数：" + page.getPages());
        for (User user : page.getRecords()) {
            System.out.println(user);
        }
    }
}
