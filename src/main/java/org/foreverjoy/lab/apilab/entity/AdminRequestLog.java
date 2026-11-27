package org.foreverjoy.lab.apilab.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("admin_request_log")
public class AdminRequestLog {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long adminId;
    private String method;
    private String path;
    private String ip;
    private Long durationMs;
    private boolean success;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createAt;


}
