package org.wg.com.login.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.wg.com.login.entity.SysUser;
import org.wg.com.login.mapper.SysUserMapper;
import org.wg.com.login.service.SysUserService;
import org.springframework.stereotype.Service;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.util.StringUtils;
import org.wg.com.login.utils.JwtHelper;
import org.wg.com.login.utils.MD5;
import org.wg.com.login.vo.LoginVo;
import org.wg.com.login.vo.RegisterVo;

import java.util.Date;

@Service
public class SysUserServiceImpl extends ServiceImpl<SysUserMapper, SysUser> implements SysUserService {

    @Override
    public String login(LoginVo loginVo) {
        String username = loginVo.getUsername();
        String password = loginVo.getPassword();

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new RuntimeException("用户名或密码不能为空");
        }

        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        SysUser sysUser = baseMapper.selectOne(wrapper);

        if (sysUser == null) {
            throw new RuntimeException("用户不存在");
        }

        if (!MD5.encrypt(password).equals(sysUser.getPassword())) {
            throw new RuntimeException("密码错误");
        }

        if (sysUser.getIsDeleted() == 1) {
            throw new RuntimeException("用户已被禁用");
        }

        String token = JwtHelper.createToken(sysUser.getId(), sysUser.getUsername(), sysUser.getType());
        return token;
    }

    @Override
    public void register(RegisterVo registerVo) {
        String username = registerVo.getUsername();
        String password = registerVo.getPassword();

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new RuntimeException("用户名或密码不能为空");
        }

        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername, username);
        Long count = baseMapper.selectCount(wrapper);
        if (count > 0) {
            throw new RuntimeException("用户名已存在");
        }

        SysUser sysUser = new SysUser();
        sysUser.setUsername(username);
        sysUser.setPassword(MD5.encrypt(password));
        sysUser.setName(registerVo.getName());
        sysUser.setPhone(registerVo.getPhone());
        sysUser.setType(registerVo.getType());
        sysUser.setCreateTime(new Date());
        sysUser.setHeadUrl("https://wpimg.wallstcn.com/f778738c-e4f8-4870-b634-56703b4acafe.gif"); // Default Avatar

        baseMapper.insert(sysUser);
    }
}
