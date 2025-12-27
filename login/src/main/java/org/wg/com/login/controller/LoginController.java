package org.wg.com.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wg.com.login.result.Result;
import org.wg.com.login.service.SysPermissionService;
import org.wg.com.login.service.SysUserService;
import org.wg.com.login.utils.JwtHelper;
import org.wg.com.login.vo.LoginVo;
import org.wg.com.login.vo.RegisterVo;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/system/index")
public class LoginController {

    @Autowired
    private SysUserService sysUserService;

    /**
     * Login Endpoint
     */
    @PostMapping("login")
    public Result login(@RequestBody LoginVo loginVo) {
        try {
            String token = sysUserService.login(loginVo);
            Map<String, Object> map = new HashMap<>();
            map.put("token", token);
            return Result.ok(map);
        } catch (RuntimeException e) {
            return Result.fail(null).setMessage(e.getMessage());
        }
    }

    /**
     * Register Endpoint
     */
    @PostMapping("register")
    public Result register(@RequestBody RegisterVo registerVo) {
        try {
            sysUserService.register(registerVo);
            return Result.ok();
        } catch (RuntimeException e) {
            return Result.fail(null).setMessage(e.getMessage());
        }
    }

    @Autowired
    private SysPermissionService sysPermissionService;

    /**
     * Get User Info via Token
     */
    @GetMapping("info")
    public Result info(HttpServletRequest request) {
        String token = request.getHeader("token");
        String username = JwtHelper.getUserName(token);
        Integer userType = JwtHelper.getUserType(token);
        Long userId = JwtHelper.getUserId(token);

        String roleCode = userType == 1 ? "admin" : (userType == 2 ? "teacher" : "student");
        List<String> perms = sysPermissionService.getPermissionsByRoleCode(roleCode);

        Map<String, Object> map = new HashMap<>();
        map.put("name", username);
        map.put("roles", roleCode.toLowerCase());
        map.put("avatar", "https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif");
        map.put("userId", userId);
        map.put("perms", perms); // Add perms list
        return Result.ok(map);
    }
}
