package com.petadopt.entity;

import java.util.Date;

public class FollowUp {
    private Integer id;
    private Integer adoptId;
    private Integer petId;
    private Integer userId;
    private Integer status;
    private Date expectedDate;
    private String petHealth;
    private Integer careScore;
    private String remark;
    private Date followTime;
    private Date createTime;

    private String username;
    private String petName;
    private String petPhoto;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getAdoptId() { return adoptId; }
    public void setAdoptId(Integer adoptId) { this.adoptId = adoptId; }
    public Integer getPetId() { return petId; }
    public void setPetId(Integer petId) { this.petId = petId; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public Integer getStatus() { return status; }
    public void setStatus(Integer status) { this.status = status; }
    public Date getExpectedDate() { return expectedDate; }
    public void setExpectedDate(Date expectedDate) { this.expectedDate = expectedDate; }
    public String getPetHealth() { return petHealth; }
    public void setPetHealth(String petHealth) { this.petHealth = petHealth; }
    public Integer getCareScore() { return careScore; }
    public void setCareScore(Integer careScore) { this.careScore = careScore; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Date getFollowTime() { return followTime; }
    public void setFollowTime(Date followTime) { this.followTime = followTime; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public String getPetPhoto() { return petPhoto; }
    public void setPetPhoto(String petPhoto) { this.petPhoto = petPhoto; }
}
