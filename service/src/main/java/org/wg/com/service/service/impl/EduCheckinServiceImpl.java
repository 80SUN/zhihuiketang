package org.wg.com.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.wg.com.service.entity.EduCheckin;
import org.wg.com.service.mapper.EduCheckinMapper;
import org.wg.com.service.service.EduCheckinService;

@Service
public class EduCheckinServiceImpl extends ServiceImpl<EduCheckinMapper, EduCheckin> implements EduCheckinService {
}
