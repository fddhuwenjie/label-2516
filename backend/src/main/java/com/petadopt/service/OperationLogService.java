package com.petadopt.service;

import com.petadopt.entity.OperationLog;
import com.petadopt.entity.PageResult;
import com.petadopt.entity.Result;
import com.petadopt.mapper.OperationLogMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import java.util.List;
import java.util.Map;

@Service
public class OperationLogService {
    @Autowired
    private OperationLogMapper logMapper;

    /**
     * 记录操作日志
     */
    public void log(Integer userId, String username, String module, String operation, 
                    String detail, HttpServletRequest request, boolean success) {
        OperationLog log = new OperationLog();
        log.setUserId(userId);
        log.setUsername(username);
        log.setModule(module);
        log.setOperation(operation);
        log.setDetail(detail);
        log.setIp(getClientIp(request));
        log.setStatus(success ? 1 : 0);
        logMapper.insert(log);
    }

    /**
     * 快捷记录方法 - 从session获取用户信息
     */
    @SuppressWarnings("unchecked")
    public void log(String module, String operation, String detail, HttpServletRequest request, boolean success) {
        Map<String, Object> user = (Map<String, Object>) request.getSession().getAttribute("user");
        Integer userId = user != null ? (Integer) user.get("id") : null;
        String username = user != null ? (String) user.get("username") : "anonymous";
        log(userId, username, module, operation, detail, request, success);
    }

    public Result<PageResult<OperationLog>> list(int page, int size, String module, String operation) {
        int offset = (page - 1) * size;
        List<OperationLog> list = logMapper.findAll(offset, size, module, operation);
        int total = logMapper.count(module, operation);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    public Result<PageResult<OperationLog>> listByUser(Integer userId, int page, int size) {
        int offset = (page - 1) * size;
        List<OperationLog> list = logMapper.findByUserId(userId, offset, size);
        int total = logMapper.countByUserId(userId);
        return Result.success(new PageResult<>(list, total, page, size));
    }

    private String getClientIp(HttpServletRequest request) {
        String ip = request.getHeader("X-Forwarded-For");
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getHeader("X-Real-IP");
        }
        if (ip == null || ip.isEmpty() || "unknown".equalsIgnoreCase(ip)) {
            ip = request.getRemoteAddr();
        }
        if (ip != null && ip.contains(",")) {
            ip = ip.split(",")[0].trim();
        }
        return ip;
    }
}
