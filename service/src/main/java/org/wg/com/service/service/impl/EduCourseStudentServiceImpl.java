package org.wg.com.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.wg.com.service.entity.EduCourseStudent;
import org.wg.com.service.mapper.EduCourseStudentMapper;
import org.wg.com.service.service.EduCourseStudentService;

@Service
public class EduCourseStudentServiceImpl extends ServiceImpl<EduCourseStudentMapper, EduCourseStudent>
        implements EduCourseStudentService {
}
