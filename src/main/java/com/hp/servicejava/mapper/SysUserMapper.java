package com.hp.servicejava.mapper;

import com.hp.servicejava.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SysUserMapper {
    SysUser selectById(Long id);

    SysUser selectByPhone(String phone);

    SysUser selectActiveByPhone(String phone);

    List<SysUser> selectAll();

    int insert(SysUser user);

    int softDelete(Long id);
}
