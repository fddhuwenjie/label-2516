package com.petadopt.controller;

import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.entity.User;
import com.petadopt.service.OperationLogService;
import com.petadopt.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.Map;

@RestController
@RequestMapping(value = "/user", produces = "application/json;charset=UTF-8")
public class UserController {
    @Autowired
    private UserService userService;
    
    @Autowired
    private OperationLogService logService;

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody Map<String, Object> params, 
                                              HttpSession session, HttpServletRequest request) {
        String username = (String) params.get("username");
        String password = (String) params.get("password");
        Integer role = (Integer) params.get("role");
        Result<Map<String, Object>> result = userService.login(username, password, role);
        if (result.getCode() == 200) {
            session.setAttribute("user", result.getData());
            session.setMaxInactiveInterval(30 * 60); // 30分钟过期
            logService.log(
                (Integer) result.getData().get("id"), username,
                "USER", "LOGIN", "用户登录成功", request, true
            );
        } else {
            logService.log(null, username, "USER", "LOGIN", 
                "登录失败: " + result.getMsg(), request, false);
        }
        return result;
    }

    @PostMapping("/logout")
    public Result<Void> logout(HttpSession session, HttpServletRequest request) {
        logService.log("USER", "LOGOUT", "用户登出", request, true);
        session.invalidate();
        return Result.success();
    }

    @GetMapping("/session")
    public Result<Map<String, Object>> getSession(HttpSession session) {
        @SuppressWarnings("unchecked")
        Map<String, Object> user = (Map<String, Object>) session.getAttribute("user");
        if (user == null) {
            return Result.error("未登录");
        }
        return Result.success(user);
    }

    @PostMapping("/register")
    public Result<Void> register(@Valid @RequestBody User user, BindingResult bindingResult,
                                  HttpServletRequest request) {
        if (bindingResult.hasErrors()) {
            return Result.error(bindingResult.getFieldError().getDefaultMessage());
        }
        Result<Void> result = userService.register(user);
        logService.log(null, user.getUsername(), "USER", "REGISTER",
            result.getCode() == 200 ? "用户注册成功" : "注册失败: " + result.getMsg(),
            request, result.getCode() == 200);
        return result;
    }

    @GetMapping("/{id}")
    public Result<User> getById(@PathVariable Integer id) {
        return userService.getById(id);
    }

    @PutMapping("/update")
    public Result<Void> update(@Valid @RequestBody User user, BindingResult bindingResult,
                                HttpServletRequest request) {
        if (bindingResult.hasErrors()) {
            return Result.error(bindingResult.getFieldError().getDefaultMessage());
        }
        Result<Void> result = userService.update(user);
        logService.log("USER", "UPDATE_PROFILE", "更新用户信息", request, result.getCode() == 200);
        return result;
    }

    @GetMapping("/list")
    public Result<PageResult<User>> list(@RequestParam(defaultValue = "1") int page,
                                         @RequestParam(defaultValue = "10") int size) {
        return userService.list(page, size);
    }

    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Integer id, @RequestParam Integer status,
                                      HttpServletRequest request) {
        Result<Void> result = userService.updateStatus(id, status);
        logService.log("USER", "UPDATE_STATUS", 
            "更新用户状态: userId=" + id + ", status=" + status, request, result.getCode() == 200);
        return result;
    }

    @PutMapping("/reset/{id}")
    public Result<Void> resetPassword(@PathVariable Integer id, HttpServletRequest request) {
        Result<Void> result = userService.resetPassword(id);
        logService.log("USER", "RESET_PASSWORD", 
            "管理员重置密码: userId=" + id, request, result.getCode() == 200);
        return result;
    }
}
