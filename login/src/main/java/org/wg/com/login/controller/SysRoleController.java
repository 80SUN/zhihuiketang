package org.wg.com.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wg.com.login.entity.SysRole;
import org.wg.com.login.result.Result;
import org.wg.com.login.service.SysRoleService;

import java.util.List;

@RestController
@RequestMapping("/admin/system/sysRole")
public class SysRoleController {

    @Autowired
    private SysRoleService sysRoleService;

    /**
     * Get all roles
     */
    @GetMapping("findAll")
    public Result<List<SysRole>> findAll() {
        return Result.ok(sysRoleService.list());
    }

    /**
     * Get role by ID
     */
    @GetMapping("get/{id}")
    public Result<SysRole> get(@PathVariable Long id) {
        return Result.ok(sysRoleService.getById(id));
    }

    /**
     * Save/Update role
     */
    @PostMapping("save")
    public Result<Void> save(@RequestBody SysRole role) {
        sysRoleService.saveOrUpdate(role);
        return Result.ok();
    }

    /**
     * Delete role
     */
    @DeleteMapping("remove/{id}")
    public Result<Void> remove(@PathVariable Long id) {
        sysRoleService.removeById(id);
        return Result.ok();
    }
}
