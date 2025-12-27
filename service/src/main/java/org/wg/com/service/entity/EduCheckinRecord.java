package org.wg.com.service.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
@TableName("edu_checkin_record")
public class EduCheckinRecord implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    private Long checkinId;

    private Long studentId;

    @TableField(fill = FieldFill.INSERT)
    private Date checkinTime;
}
