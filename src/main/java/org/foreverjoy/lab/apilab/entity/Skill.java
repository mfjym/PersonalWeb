package org.foreverjoy.lab.apilab.entity;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("skill")
public class Skill {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String category;
    private String level;
    private String description;
    private Integer sortOrder;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
