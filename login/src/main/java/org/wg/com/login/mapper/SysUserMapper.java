package org.wg.com.login.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.wg.com.login.entity.SysUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SysUserMapper extends BaseMapper<SysUser> {
}
