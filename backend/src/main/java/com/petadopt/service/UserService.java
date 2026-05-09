package com.petadopt.service;

import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.entity.User;
import com.petadopt.mapper.UserMapper;
import com.petadopt.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public Result<Map<String, Object>> login(String username, String password, Integer role) {
        User user = userMapper.findByUsername(username);
        if (user == null) {
            return Result.error("用户不存在");
        }
        // 使用BCrypt验证密码
        if (!PasswordUtil.matches(password, user.getPassword())) {
            return Result.error("密码错误");
        }
        if (!user.getRole().equals(role)) {
            return Result.error("登录身份不匹配");
        }
        if (user.getStatus() == 0) {
            return Result.error("账号已被禁用");
        }
        Map<String, Object> data = new HashMap<>();
        data.put("id", user.getId());
        data.put("username", user.getUsername());
        data.put("role", user.getRole());
        return Result.success(data);
    }

    public Result<Void> register(User user) {
        if (userMapper.findByUsername(user.getUsername()) != null) {
            return Result.error("用户名已存在");
        }
        if (user.getPhone() != null && !user.getPhone().isEmpty() && userMapper.checkPhone(user.getPhone(), null) > 0) {
            return Result.error("手机号已被使用");
        }
        if (user.getEmail() != null && !user.getEmail().isEmpty() && userMapper.checkEmail(user.getEmail(), null) > 0) {
            return Result.error("邮箱已被使用");
        }
        // 使用BCrypt加密存储
        user.setPassword(PasswordUtil.encode(user.getPassword()));
        user.setRole(0);
        user.setStatus(1);
        userMapper.insert(user);
        return Result.success();
    }

    public Result<User> getById(Integer id) {
        User user = userMapper.findById(id);
        if (user != null) user.setPassword(null);
        return Result.success(user);
    }

    public Result<Void> update(User user) {
        if (user.getPhone() != null && !user.getPhone().isEmpty() && userMapper.checkPhone(user.getPhone(), user.getId()) > 0) {
            return Result.error("手机号已被使用");
        }
        if (user.getEmail() != null && !user.getEmail().isEmpty() && userMapper.checkEmail(user.getEmail(), user.getId()) > 0) {
            return Result.error("邮箱已被使用");
        }
        // 如果要修改密码，需要验证原密码
        if (user.getPassword() != null && !user.getPassword().isEmpty()) {
            if (user.getOldPassword() == null || user.getOldPassword().isEmpty()) {
                return Result.error("请输入原密码");
            }
            User existingUser = userMapper.findById(user.getId());
            if (existingUser == null) {
                return Result.error("用户不存在");
            }
            if (!PasswordUtil.matches(user.getOldPassword(), existingUser.getPassword())) {
                return Result.error("原密码错误");
            }
            user.setPassword(PasswordUtil.encode(user.getPassword()));
        }
        userMapper.update(user);
        return Result.success();
    }

    public Result<PageResult<User>> list(int page, int size) {
        int offset = (page - 1) * size;
        List<User> list = userMapper.findAll(offset, size);
        list.forEach(u -> u.setPassword(null));
        int total = userMapper.count();
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<Void> updateStatus(Integer id, Integer status) {
        User user = userMapper.findById(id);
        if (user == null) return Result.error("用户不存在");
        user.setStatus(status);
        userMapper.update(user);
        return Result.success();
    }

    public Result<Void> resetPassword(Integer id) {
        User user = userMapper.findById(id);
        if (user == null) return Result.error("用户不存在");
        // 重置密码为123456，前端会先MD5加密再传输，所以这里存储MD5(123456)的BCrypt值
        // MD5("123456") = "e10adc3949ba59abbe56e057f20f883e"
        user.setPassword(PasswordUtil.encode("e10adc3949ba59abbe56e057f20f883e"));
        userMapper.update(user);
        return Result.success();
    }

    public User findByEmail(String email) {
        return userMapper.findByEmail(email);
    }
}
