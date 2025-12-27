package org.wg.com.service.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;
import org.wg.com.service.entity.EduCheckinRecord;
import org.wg.com.service.mapper.EduCheckinRecordMapper;
import org.wg.com.service.service.EduCheckinRecordService;

@Service
public class EduCheckinRecordServiceImpl extends ServiceImpl<EduCheckinRecordMapper, EduCheckinRecord>
        implements EduCheckinRecordService {
}
