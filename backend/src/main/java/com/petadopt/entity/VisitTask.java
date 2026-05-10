package com.petadopt.entity;

import java.util.Date;

public class VisitTask {
    private Integer id;
    private Integer adoptId;
    private Integer userId;
    private Integer petId;
    private Integer status;
    private Date expectedVisitDate;
    private Date createTime;

    private String username;
    private String petName;
    private String petPhoto;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getAdoptId() { return adoptId; }
    public void setAdoptId(Integer adoptId) { this.adoptId = adoptId; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getPetId() { return petId; }
    public void setPetId(Integer petId) { this.petId = petId; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Date getExpectedVisitDate() { return expectedVisitDate; }
    public void setExpectedVisitDate(Date expectedVisitDate) { this.expectedVisitDate = expectedVisitDate; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public String getPetPhoto() { return petPhoto; }
    public void setPetPhoto(String petPhoto) { this.petPhoto = petPhoto; }
}
