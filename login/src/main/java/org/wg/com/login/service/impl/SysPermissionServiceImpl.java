package org.wg.com.login.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.wg.com.login.entity.SysPermission;
import org.wg.com.login.entity.SysRole;
import org.wg.com.login.entity.SysRolePermission;
import org.wg.com.login.mapper.SysPermissionMapper;
import org.wg.com.login.mapper.SysRoleMapper;
import org.wg.com.login.mapper.SysRolePermissionMapper;
import org.wg.com.login.service.SysPermissionService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SysPermissionServiceImpl extends ServiceImpl<SysPermissionMapper, SysPermission>
        implements SysPermissionService {

    @Autowired
    private SysRolePermissionMapper sysRolePermissionMapper;

    @Autowired
    private SysRoleMapper sysRoleMapper;

    @Override
    @Transactional
    public void assignPermissions(Long roleId, List<Long> permissionIds) {
        // 1. Clear existing assignments
        LambdaQueryWrapper<SysRolePermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysRolePermission::getRoleId, roleId);
        sysRolePermissionMapper.delete(wrapper);

        // 2. Insert new assignments
        for (Long permissionId : permissionIds) {
            SysRolePermission srp = new SysRolePermission();
            srp.setRoleId(roleId);
            srp.setPermissionId(permissionId);
            sysRolePermissionMapper.insert(srp);
        }
    }

    @Override
    public List<String> getPermissionsByRoleCode(String roleCode) {
        // 1. Find Role ID
        LambdaQueryWrapper<SysRole> roleWrapper = new LambdaQueryWrapper<>();
        roleWrapper.eq(SysRole::getRoleCode, roleCode);
        SysRole role = sysRoleMapper.selectOne(roleWrapper);
        if (role == null)
            return null;

        // 2. Find Permission IDs for Role
        LambdaQueryWrapper<SysRolePermission> rpWrapper = new LambdaQueryWrapper<>();
        rpWrapper.eq(SysRolePermission::getRoleId, role.getId());
        List<SysRolePermission> rpList = sysRolePermissionMapper.selectList(rpWrapper);

        List<Long> pIds = rpList.stream().map(SysRolePermission::getPermissionId).collect(Collectors.toList());
        if (pIds.isEmpty())
            return List.of();

        // 3. Find Permission Strings
        List<SysPermission> permissions = baseMapper.selectBatchIds(pIds);
        return permissions.stream()
                .map(SysPermission::getPerms)
                .filter(p -> p != null && !p.isEmpty())
                .collect(Collectors.toList());
    }

    @Override
    public List<Long> getPermissionIdsByRoleId(Long roleId) {
        LambdaQueryWrapper<SysRolePermission> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysRolePermission::getRoleId, roleId);
        List<SysRolePermission> rpList = sysRolePermissionMapper.selectList(wrapper);
        return rpList.stream().map(SysRolePermission::getPermissionId).collect(Collectors.toList());
    }
}
