package org.foreverjoy.lab.apilab.entity;


import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.List;

@Data
@TableName("project")
public class Project {

    @TableId(type = IdType.AUTO)
    private Long id;
    private String title;
    private String slug;
    private String summary;
    private String coverUrl;
    private String techStack;
    private String status;
    private String content;
    private String repoUrl;
    private String demoUrl;
    private LocalDateTime statedOn;
    private LocalDateTime endedOn;
    private boolean isFeatured;
    private boolean isPublished;
    private Integer viewCount;
    private Integer sortOrder;
    @TableLogic
    private boolean deleted;
    private LocalDateTime createAt;
    private LocalDateTime updateAt;




}
