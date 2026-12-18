package com.hp.servicejava.mapper;

import com.hp.servicejava.entity.SysRole;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SysRoleMapper {
    SysRole selectById(Long id);

    String selectActiveRoleCodeByUserId(Long userId);

    List<SysRole> selectAll();

    int insert(SysRole role);

    int softDelete(Long id);
}
