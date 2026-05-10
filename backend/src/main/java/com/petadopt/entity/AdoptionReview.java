package com.petadopt.entity;

import java.util.Date;

public class AdoptionReview {
    private Integer id;
    private Integer adoptId;
    private Integer petId;
    private Integer userId;
    private Integer score;
    private String content;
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
    public Integer getScore() { return score; }
    public void setScore(Integer score) { this.score = score; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPetName() { return petName; }
    public void setPetName(String petName) { this.petName = petName; }
    public String getPetPhoto() { return petPhoto; }
    public void setPetPhoto(String petPhoto) { this.petPhoto = petPhoto; }
}
