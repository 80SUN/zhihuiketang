package org.wg.com.login.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.wg.com.login.entity.SysPermission;
import org.wg.com.login.result.Result;
import org.wg.com.login.service.SysPermissionService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin/system/sysPermission")
public class SysPermissionController {

    @Autowired
    private SysPermissionService sysPermissionService;

    /**
     * Get all permissions as a tree (for Admin config)
     */
    @GetMapping("list")
    public Result<List<SysPermission>> list() {
        return Result.ok(sysPermissionService.list());
    }

    /**
     * Get assigned permission IDs for a specific role
     */
    @GetMapping("toAssign/{roleId}")
    public Result<List<Long>> getAssign(@PathVariable Long roleId) {
        return Result.ok(sysPermissionService.getPermissionIdsByRoleId(roleId));
    }

    /**
     * Assign permissions to a role
     * Expected JSON: { "roleId": 1, "permissionIds": [1, 2, 3] }
     */
    @PostMapping("toAssign")
    @SuppressWarnings("unchecked")
    public Result<Void> toAssign(@RequestBody Map<String, Object> map) {
        Long roleId = Long.valueOf(map.get("roleId").toString());
        List<Integer> pIds = (List<Integer>) map.get("permissionIds");
        List<Long> permissionIds = pIds.stream()
                .map(Integer::longValue)
                .collect(java.util.stream.Collectors.toList());

        sysPermissionService.assignPermissions(roleId, permissionIds);
        return Result.ok();
    }
}
