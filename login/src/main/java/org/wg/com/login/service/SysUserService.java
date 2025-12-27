package org.wg.com.login.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.wg.com.login.entity.SysUser;

import org.wg.com.login.vo.LoginVo;
import org.wg.com.login.vo.RegisterVo;

public interface SysUserService extends IService<SysUser> {
    String login(LoginVo loginVo);

    void register(RegisterVo registerVo);
}
