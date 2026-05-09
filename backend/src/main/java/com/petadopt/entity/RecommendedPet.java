package com.petadopt.entity;

public class RecommendedPet extends Pet {
    private Integer matchScore;
    private String matchPercentage;

    public Integer getMatchScore() { return matchScore; }
    public void setMatchScore(Integer matchScore) { this.matchScore = matchScore; }
    public String getMatchPercentage() { return matchPercentage; }
    public void setMatchPercentage(String matchPercentage) { this.matchPercentage = matchPercentage; }
}
