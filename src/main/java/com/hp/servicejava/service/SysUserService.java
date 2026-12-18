package com.hp.servicejava.service;

import com.hp.servicejava.entity.SysUser;

import java.util.List;

public interface SysUserService {
    SysUser findById(Long id);

    List<SysUser> findAll();

    int save(SysUser user);

    int softDelete(Long id);
}
