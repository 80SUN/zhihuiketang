package org.wg.com.login.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.wg.com.login.entity.SysRole;
import org.wg.com.login.mapper.SysRoleMapper;
import org.wg.com.login.service.SysRoleService;
import org.springframework.stereotype.Service;

@Service
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements SysRoleService {
}
