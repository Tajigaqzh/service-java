package com.hp.servicejava.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SysRole {
    private Long id;
    private String roleCode, roleName, description;
    private Integer status, deleted;
    private LocalDateTime createdAt, updatedAt;
}
