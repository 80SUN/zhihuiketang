package org.wg.com.login.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.wg.com.login.entity.SysUser;
import org.wg.com.login.mapper.SysUserMapper;
import org.wg.com.login.service.SysUserService;
import org.springframework.stereotype.Service;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {
}
