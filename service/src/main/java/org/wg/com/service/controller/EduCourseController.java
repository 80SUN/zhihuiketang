package org.wg.com.service.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wg.com.service.entity.EduCourse;
import org.wg.com.service.result.Result;
import org.wg.com.service.service.EduCourseService;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/admin/edu/course")
public class EduCourseController {

    @Autowired
    private EduCourseService eduCourseService;

    @Autowired
    private org.wg.com.service.service.EduCourseStudentService eduCourseStudentService;

    /**
     * 根据教师ID查询课程列表
     */
    @GetMapping("list/{teacherId}")
    public Result<List<EduCourse>> list(@PathVariable Long teacherId, HttpServletRequest request) {
        // 如果 teacherId 为 0，尝试从 token 获取
        Long targetId = teacherId;
        if (targetId == 0) {
            String token = request.getHeader("token");
            targetId = org.wg.com.service.utils.JwtHelper.getUserId(token);
        }
        LambdaQueryWrapper<EduCourse> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(EduCourse::getTeacherId, targetId);
        wrapper.orderByDesc(EduCourse::getCreateTime);
        return Result.ok(eduCourseService.list(wrapper));
    }

    /**
     * 保存/更新课程
     */
    @PostMapping("save")
    public Result<Void> save(@RequestBody EduCourse eduCourse, HttpServletRequest request) {
        // 从 token 中获取当前登录用户的 ID 填入为教师 ID
        String token = request.getHeader("token");
        Long teacherId = org.wg.com.service.utils.JwtHelper.getUserId(token);
        if (teacherId == null) {
            return Result.fail("未检测到登录信息，请重新登录");
        }
        eduCourse.setTeacherId(teacherId);

        // 手动填充时间戳（防止自动填充未生效）
        if (eduCourse.getId() == null) {
            eduCourse.setCreateTime(new java.util.Date());
        }
        eduCourse.setUpdateTime(new java.util.Date());

        eduCourseService.saveOrUpdate(eduCourse);
        return Result.ok();
    }

    /**
     * 删除课程
     */
    @DeleteMapping("remove/{id}")
    public Result<Void> remove(@PathVariable Long id) {
        eduCourseService.removeById(id);
        return Result.ok();
    }

    /**
     * 根据ID获取课程信息
     */
    @GetMapping("get/{id}")
    public Result<EduCourse> get(@PathVariable Long id) {
        return Result.ok(eduCourseService.getById(id));
    }

    /**
     * 获取全量课程列表（供选课中心使用）
     */
    @GetMapping("all")
    public Result<List<EduCourse>> all() {
        return Result.ok(eduCourseService.list(null));
    }

    /**
     * 获取当前登录学生已加入的课程列表
     */
    @GetMapping("my-courses")
    public Result<List<EduCourse>> myCourses(HttpServletRequest request) {
        String token = request.getHeader("token");
        Long studentId = org.wg.com.service.utils.JwtHelper.getUserId(token);
        if (studentId == null) {
            return Result.fail("会话已失效");
        }

        // 查询关联表获取课程ID
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<org.wg.com.service.entity.EduCourseStudent> wrapper = new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.eq(org.wg.com.service.entity.EduCourseStudent::getStudentId, studentId);
        java.util.List<Long> courseIds = eduCourseStudentService.list(wrapper).stream()
                .map(org.wg.com.service.entity.EduCourseStudent::getCourseId)
                .collect(java.util.stream.Collectors.toList());

        if (courseIds.isEmpty()) {
            return Result.ok(new java.util.ArrayList<>());
        }

        // 查询课程详情
        return Result.ok(eduCourseService.listByIds(courseIds));
    }

    /**
     * 学生加入课程
     */
    @PostMapping("join/{courseId}")
    public Result<Void> join(@PathVariable Long courseId, HttpServletRequest request) {
        String token = request.getHeader("token");
        Long studentId = org.wg.com.service.utils.JwtHelper.getUserId(token);
        if (studentId == null) {
            return Result.fail("请先登录");
        }

        // 检查是否已加入
        com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<org.wg.com.service.entity.EduCourseStudent> wrapper = new com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper<>();
        wrapper.eq(org.wg.com.service.entity.EduCourseStudent::getCourseId, courseId);
        wrapper.eq(org.wg.com.service.entity.EduCourseStudent::getStudentId, studentId);
        if (eduCourseStudentService.count(wrapper) > 0) {
            return Result.fail("您已在课程中，无需重复加入");
        }

        org.wg.com.service.entity.EduCourseStudent enrollment = new org.wg.com.service.entity.EduCourseStudent();
        enrollment.setCourseId(courseId);
        enrollment.setStudentId(studentId);
        enrollment.setJoinTime(new java.util.Date());
        eduCourseStudentService.save(enrollment);

        return Result.ok();
    }
}
