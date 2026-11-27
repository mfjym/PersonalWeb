package org.foreverjoy.lab.apilab.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("time_line")
public class TimeLine {

    @TableId(type = IdType.AUTO)
    private Long id;
    private LocalDateTime occurredOn;
    private String title;
    private String description;
    private Integer sortOrder;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;
}
