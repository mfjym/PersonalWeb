package org.foreverjoy.lab.apilab.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("profile")
public class Profile {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String displayName;
    private String headLine;
    private String statusText;
    private String bio;
    private String avatarUrl;
    private String email;
    private String githubUrl;
    private String otherUrl;
    private String resumeUrl;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;



}
