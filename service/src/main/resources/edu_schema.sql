-- ----------------------------
-- 课程表
-- ----------------------------
CREATE TABLE `edu_course` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '课程ID',
  `teacher_id` bigint(20) NOT NULL COMMENT '教师ID',
  `title` varchar(100) NOT NULL COMMENT '课程标题',
  `description` text COMMENT '课程描述',
  `cover` varchar(255) DEFAULT NULL COMMENT '封面图',
  `status` tinyint(1) DEFAULT '1' COMMENT '状态 (1:进行中, 0:已结课)',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- ----------------------------
-- 选课表
-- ----------------------------
CREATE TABLE `edu_course_student` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `course_id` bigint(20) NOT NULL,
  `student_id` bigint(20) NOT NULL,
  `join_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_course_student` (`course_id`,`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='选课管理';

-- ----------------------------
-- 签到任务表 (网课在线签到)
-- ----------------------------
CREATE TABLE `edu_checkin` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `course_id` bigint(20) NOT NULL,
  `teacher_id` bigint(20) NOT NULL,
  `title` varchar(100) DEFAULT '课堂签到',
  `start_time` datetime NOT NULL,
  `end_time` datetime NOT NULL,
  `status` tinyint(1) DEFAULT '1' COMMENT '1:有效, 0:失效',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='在线签到任务';

-- ----------------------------
-- 签到记录表
-- ----------------------------
CREATE TABLE `edu_checkin_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `checkin_id` bigint(20) NOT NULL,
  `student_id` bigint(20) NOT NULL,
  `checkin_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_checkin_student` (`checkin_id`,`student_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='签到明细';

-- ----------------------------
-- 作业/测验表
-- ----------------------------
CREATE TABLE `edu_assignment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `course_id` bigint(20) NOT NULL,
  `title` varchar(200) NOT NULL,
  `content` text COMMENT '作业内容',
  `deadline` datetime DEFAULT NULL,
  `type` tinyint(1) DEFAULT '1' COMMENT '1:作业, 2:测验',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='作业管理';

-- ----------------------------
-- 作业提交与AI评分表
-- ----------------------------
CREATE TABLE `edu_assignment_submission` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `assignment_id` bigint(20) NOT NULL,
  `student_id` bigint(20) NOT NULL,
  `content` text COMMENT '提交文本',
  `file_url` varchar(255) DEFAULT NULL COMMENT '提交附件',
  `score` decimal(5,2) DEFAULT NULL COMMENT '评分',
  `feedback` text COMMENT '教师评语',
  `ai_feedback` text COMMENT 'AI点评建议',
  `submit_time` datetime DEFAULT CURRENT_TIMESTAMP,
  `status` tinyint(1) DEFAULT '0' COMMENT '0:未批改, 1:已批改',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生提交记录';
