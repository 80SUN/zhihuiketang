package org.wg.com.login.controller;

import org.wg.com.login.entity.SysUser;
import org.wg.com.login.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/sysUser")
public class SysUserController {

    @Autowired
    private SysUserService sysUserService;

    @GetMapping("/findAll")
    public List<SysUser> findAll() {
        return sysUserService.list();
    }

    @GetMapping("/{id}")
    public SysUser getById(@PathVariable Long id) {
        return sysUserService.getById(id);
    }

    @PostMapping("/save")
    public boolean save(@RequestBody SysUser user) {
        return sysUserService.save(user);
    }

    @PutMapping("/update")
    public boolean update(@RequestBody SysUser user) {
        return sysUserService.updateById(user);
    }

    @DeleteMapping("/remove/{id}")
    public boolean remove(@PathVariable Long id) {
        return sysUserService.removeById(id);
    }
}
