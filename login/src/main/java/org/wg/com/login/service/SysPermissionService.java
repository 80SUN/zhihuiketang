package org.wg.com.login.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.wg.com.login.entity.SysPermission;
import java.util.List;

public interface SysPermissionService extends IService<SysPermission> {
    // Assign permissions to a role
    void assignPermissions(Long roleId, List<Long> permissionIds);

    // Get permission strings for a specific role code
    List<String> getPermissionsByRoleCode(String roleCode);

    // Get assigned permission IDs for a role
    List<Long> getPermissionIdsByRoleId(Long roleId);
}
