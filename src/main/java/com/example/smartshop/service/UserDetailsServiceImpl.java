package com.example.smartshop.service;

import com.example.smartshop.entity.User;
import com.example.smartshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 1. 查询用户
        User user = userMapper.findByUsername(username);
        if (user == null) {
            throw new UsernameNotFoundException("用户不存在: " + username);
        }

        // 2. 查询用户角色
        List<String> roles = userMapper.findRolesByUserId(user.getId());

        // 3. 构建权限列表
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        for (String role : roles) {
            authorities.add(new SimpleGrantedAuthority(role));
        }

        // 4. 返回 UserDetails 对象
        // 注意：密码直接使用数据库中的值（包含 {noop} 前缀）
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),   // ← 保持原样，包含 "{noop}" 前缀
                authorities
        );
    }
}