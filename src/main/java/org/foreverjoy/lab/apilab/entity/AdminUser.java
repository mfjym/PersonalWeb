package org.foreverjoy.lab.apilab.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("admin_user")
public class AdminUser {
    @TableId(type = IdType.AUTO)
    private Long id;
    private String username;

    @JsonIgnore
    private String password;
    private String avatar_url;
    private LocalDateTime lastLoginAt;
    private String lastLoginIp;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

}
