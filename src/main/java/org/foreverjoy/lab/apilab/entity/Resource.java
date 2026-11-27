package org.foreverjoy.lab.apilab.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("resource")
public class Resource {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String url;
    private String summary;
    private String reason;
    private Long categoryId;
    private String coverId;
    private boolean isPublished;
    private boolean isBroken;
    private Integer visitCount;
    private Integer sortOrder;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

}
