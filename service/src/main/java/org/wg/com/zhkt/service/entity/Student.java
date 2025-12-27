package org.wg.com.zhkt.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
@TableName("edu_student")
public class Student implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId
    private String id; // Linked to SysUser ID

    private String name;

    private String studentNo;

    private String classId;

    private Integer sex;

    @TableLogic
    private Boolean isDeleted;

    @TableField(fill = FieldFill.INSERT)
    private Date gmtCreate;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private Date gmtModified;
}
