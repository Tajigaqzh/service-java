package com.hp.servicejava;

import com.hp.servicejava.mapper.SysRoleMapper;
import com.hp.servicejava.mapper.SysUserMapper;
import com.hp.servicejava.entity.SysRole;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ServiceJavaApplicationTests {

    @Autowired
    private SysRoleMapper sysRoleMapper;

    private SysUserMapper sysUserMapper;



    @Test
    void contextLoads() {
    }



    @Test
    void testSysRoleMapperSelectAll() {
        List<SysRole> roles = sysRoleMapper.selectAll();
        assertNotNull(roles, "角色查询结果不应为 null");
    }


}
