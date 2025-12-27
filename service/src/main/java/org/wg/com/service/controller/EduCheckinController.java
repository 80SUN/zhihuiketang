package org.wg.com.service.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wg.com.service.entity.EduCheckin;
import org.wg.com.service.entity.EduCheckinRecord;
import org.wg.com.service.result.Result;
import org.wg.com.service.service.EduCheckinRecordService;
import org.wg.com.service.service.EduCheckinService;
import org.wg.com.service.utils.JwtHelper;

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/admin/edu/checkin")
public class EduCheckinController {

    @Autowired
    private EduCheckinService eduCheckinService;

    @Autowired
    private EduCheckinRecordService eduCheckinRecordService;

    /**
     * 教师发起签到
     */
    @PostMapping("create")
    public Result<Void> create(@RequestBody EduCheckin eduCheckin, HttpServletRequest request) {
        String token = request.getHeader("token");
        Long teacherId = JwtHelper.getUserId(token);
        if (teacherId == null)
            return Result.fail("请先登录");

        eduCheckin.setTeacherId(teacherId);
        // 设置默认结束时间为 5 分钟后，如果没传的话
        if (eduCheckin.getEndTime() == null) {
            eduCheckin.setEndTime(new Date(System.currentTimeMillis() + 5 * 60 * 1000));
        }
        eduCheckin.setStartTime(new Date());
        eduCheckin.setStatus(1);
        eduCheckinService.save(eduCheckin);
        return Result.ok();
    }

    /**
     * 根据课程ID获取签到历史
     */
    @GetMapping("list/{courseId}")
    public Result<List<EduCheckin>> list(@PathVariable Long courseId) {
        LambdaQueryWrapper<EduCheckin> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EduCheckin::getCourseId, courseId);
        wrapper.orderByDesc(EduCheckin::getStartTime);
        return Result.ok(eduCheckinService.list(wrapper));
    }

    /**
     * 学生点名签到
     */
    @PostMapping("submit/{checkinId}")
    public Result<Void> submit(@PathVariable Long checkinId, HttpServletRequest request) {
        String token = request.getHeader("token");
        Long studentId = JwtHelper.getUserId(token);
        if (studentId == null)
            return Result.fail("未检测到登录信息");

        // 校验签到是否有效
        EduCheckin checkin = eduCheckinService.getById(checkinId);
        if (checkin == null || checkin.getStatus() == 0) {
            return Result.fail("该签到已失效或不存在");
        }
        if (new Date().after(checkin.getEndTime())) {
            return Result.fail("签到已结束");
        }

        // 校验是否已签到
        LambdaQueryWrapper<EduCheckinRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EduCheckinRecord::getCheckinId, checkinId);
        wrapper.eq(EduCheckinRecord::getStudentId, studentId);
        if (eduCheckinRecordService.count(wrapper) > 0) {
            return Result.fail("您已完成签到，请勿重复操作");
        }

        EduCheckinRecord record = new EduCheckinRecord();
        record.setCheckinId(checkinId);
        record.setStudentId(studentId);
        record.setCheckinTime(new Date());
        eduCheckinRecordService.save(record);

        return Result.ok();
    }

    /**
     * 获取指定签到任务的记录列表（供教师查看）
     */
    @GetMapping("records/{checkinId}")
    public Result<List<EduCheckinRecord>> records(@PathVariable Long checkinId) {
        LambdaQueryWrapper<EduCheckinRecord> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EduCheckinRecord::getCheckinId, checkinId);
        return Result.ok(eduCheckinRecordService.list(wrapper));
    }
}
