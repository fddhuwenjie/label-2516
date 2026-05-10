package com.petadopt.entity;

import java.math.BigDecimal;
import java.util.Date;

public class Pet {
    private Integer id;
    private String name;
    private String breed;
    private Integer age;
    private String gender;
    private String health;
    private Integer adoptStatus;
    private BigDecimal goodRatingRate;
    private String photo;
    private String description;
    private Date createTime;

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBreed() { return breed; }
    public void setBreed(String breed) { this.breed = breed; }
    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getHealth() { return health; }
    public void setHealth(String health) { this.health = health; }
    public Integer getAdoptStatus() { return adoptStatus; }
    public void setAdoptStatus(Integer adoptStatus) { this.adoptStatus = adoptStatus; }
    public BigDecimal getGoodRatingRate() { return goodRatingRate; }
    public void setGoodRatingRate(BigDecimal goodRatingRate) { this.goodRatingRate = goodRatingRate; }
    public String getPhoto() { return photo; }
    public void setPhoto(String photo) { this.photo = photo; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public Date getCreateTime() { return createTime; }
    public void setCreateTime(Date createTime) { this.createTime = createTime; }
}
