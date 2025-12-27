package org.wg.com.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.wg.com.service.entity.EduCourse;
import org.wg.com.service.mapper.EduCourseMapper;
import org.wg.com.service.service.EduCourseService;

@Service
public class EduCourseServiceImpl extends ServiceImpl<EduCourseMapper, EduCourse> implements EduCourseService {
}
