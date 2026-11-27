package org.foreverjoy.lab.apilab.entity;


import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("article")
public class Article {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long sectionId;
    private String title;
    private String slug;
    private String summary;
    private String coverUrl;
    private String content;
    private String status;
    private boolean isPublic;
    private boolean isPinned;
    private Integer wordCount;
    private Integer viewCount;
    @TableLogic
    private boolean deleted;
    private LocalDateTime publishedAt;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;

}
