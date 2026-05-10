package com.petadopt.entity;

import java.util.Date;

public class VisitRecord {
    private Integer id;
    private Integer visitTaskId;
    private Integer adoptId;
    private String petHealth;
    private Integer careScore;
    private String remark;
    private Date visitTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public Integer getVisitTaskId() { return visitTaskId; }
    public void setVisitTaskId(Integer visitTaskId) { this.visitTaskId = visitTaskId; }
    public Integer getAdoptId() { return adoptId; }
    public void setAdoptId(Integer adoptId) { this.adoptId = adoptId; }
    public String getPetHealth() { return petHealth; }
    public void setPetHealth(String petHealth) { this.petHealth = petHealth; }
    public Integer getCareScore() { return careScore; }
    public void setCareScore(Integer careScore) { this.careScore = careScore; }
    public String getRemark() { return remark; }
    public void setRemark(String remark) { this.remark = remark; }
    public Date getVisitTime() { return visitTime; }
    public void setVisitTime(Date visitTime) { this.visitTime = visitTime; }
}
