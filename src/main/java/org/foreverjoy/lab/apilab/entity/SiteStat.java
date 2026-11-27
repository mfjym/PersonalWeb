package org.foreverjoy.lab.apilab.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("site_stat")
public class SiteStat {

    @TableId(type = IdType.AUTO)
    private Long id;
    private LocalDateTime statDate;
    private Integer articleCount;
    private Integer resourceCount;
    private Integer projectCount;
    private Integer messageCount;
    private Integer userCount;
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createAt;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateAt;
}
