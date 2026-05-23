package com.auction.livestream.mapper;

import com.auction.livestream.entity.User;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class MapperScanTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    void testMapperInjected() {
        assertNotNull(userMapper);
    }

    @Test
    void testLambdaQueryWrapperBuild() {
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getId, 1L);
        assertNotNull(wrapper);
    }
}
