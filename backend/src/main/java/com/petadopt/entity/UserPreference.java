package com.petadopt.entity;

import java.util.Date;

public class UserPreference {
    private Integer id;
    private Integer userId;
    private String preferredBreeds;
    private Integer minAge;
    private Integer maxAge;
    private String preferredGender;
    private String preferredHealth;
    private Date createTime;
    private Date updateTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    public String getPreferredBreeds() { return preferredBreeds; }
    public void setPreferredBreeds(String preferredBreeds) { this.preferredBreeds = preferredBreeds; }
    public Integer getMinAge() { return minAge; }
    public void setMinAge(Integer minAge) { this.minAge = minAge; }
    public Integer getMaxAge() { return maxAge; }
    public void setMaxAge(Integer maxAge) { this.maxAge = maxAge; }
    public String getPreferredGender() { return preferredGender; }
    public void setPreferredGender(String preferredGender) { this.preferredGender = preferredGender; }
    public String getPreferredHealth() { return preferredHealth; }
    public void setPreferredHealth(String preferredHealth) { this.preferredHealth = preferredHealth; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public Date getUpdateTime() { return updateTime; }
    public void setUpdateTime(Date updateTime) { this.updateTime = updateTime; }
}
