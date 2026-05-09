package com.petadopt.entity;

import java.util.Date;

/**
 * 操作日志实体
 */
public class OperationLog {
    private Integer id;
    private Integer userId;
    private String username;
    private String operation;    // 操作类型：LOGIN, LOGOUT, REGISTER, UPDATE_PROFILE, APPLY_ADOPT, etc.
    private String module;       // 模块：USER, PET, ADOPT
    private String detail;       // 详细信息
    private String ip;           // 操作IP
    private Integer status;      // 0:失败 1:成功
    private Date createTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getOperation() { return operation; }
    public void setOperation(String operation) { this.operation = operation; }
    public String getModule() { return module; }
    public void setModule(String module) { this.module = module; }
    public String getDetail() { return detail; }
    public void setDetail(String detail) { this.detail = detail; }
    public String getIp() { return ip; }
    public void setIp(String ip) { this.ip = ip; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}
