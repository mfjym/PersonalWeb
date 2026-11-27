package org.foreverjoy.lab.apilab.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("contact_message")
public class ContactMessage {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String name;
    private String email;
    private String content;
    private String status;
    private String ip;
    private LocalDateTime repliedAt;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createAt;
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateAt;
}
