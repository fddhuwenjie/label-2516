package com.petadopt.service;

import com.petadopt.entity.RecommendedPet;
import com.petadopt.entity.Result;
import com.petadopt.entity.UserPreference;
import com.petadopt.entity.Pet;
import com.petadopt.mapper.PetMapper;
import com.petadopt.mapper.UserPreferenceMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserPreferenceService {
    @Autowired
    private UserPreferenceMapper userPreferenceMapper;
    
    @Autowired
    private PetMapper petMapper;

    public Result<UserPreference> getByUserId(Integer userId) {
        UserPreference preference = userPreferenceMapper.findByUserId(userId);
        return Result.success(preference);
    }

    public Result<Void> save(UserPreference preference) {
        UserPreference existing = userPreferenceMapper.findByUserId(preference.getUserId());
        if (existing != null) {
            preference.setId(existing.getId());
            userPreferenceMapper.update(preference);
        } else {
            userPreferenceMapper.insert(preference);
        }
        return Result.success();
    }

    public Result<List<RecommendedPet>> getRecommendations(Integer userId) {
        UserPreference preference = userPreferenceMapper.findByUserId(userId);
        
        List<Pet> availablePets = petMapper.findAll().stream()
                .filter(p -> p.getAdoptStatus() == 0)
                .collect(Collectors.toList());

        List<RecommendedPet> recommendations = new ArrayList<>();

        if (preference == null || isPreferenceEmpty(preference)) {
            availablePets.sort(Comparator.comparing(Pet::getCreateTime).reversed());
            for (Pet pet : availablePets) {
                RecommendedPet rp = createRecommendedPet(pet, 0);
                recommendations.add(rp);
            }
            if (recommendations.size() > 10) {
                recommendations = new ArrayList<>(recommendations.subList(0, 10));
            }
            return Result.success(recommendations);
        }

        List<String> preferredBreedList = null;
        if (preference.getPreferredBreeds() != null && !preference.getPreferredBreeds().isEmpty()) {
            preferredBreedList = Arrays.asList(preference.getPreferredBreeds().split(","));
        }

        for (Pet pet : availablePets) {
            int score = calculateMatchScore(pet, preference, preferredBreedList);
            RecommendedPet rp = createRecommendedPet(pet, score);
            recommendations.add(rp);
        }

        recommendations.sort(Comparator.comparingInt(RecommendedPet::getMatchScore).reversed());

        if (recommendations.size() > 10) {
            recommendations = recommendations.subList(0, 10);
        }

        return Result.success(recommendations);
    }

    private boolean isPreferenceEmpty(UserPreference preference) {
        return (preference.getPreferredBreeds() == null || preference.getPreferredBreeds().isEmpty())
                && preference.getMinAge() == null
                && preference.getMaxAge() == null
                && (preference.getPreferredGender() == null || preference.getPreferredGender().isEmpty())
                && (preference.getPreferredHealth() == null || preference.getPreferredHealth().isEmpty());
    }

    private int calculateMatchScore(Pet pet, UserPreference preference, List<String> preferredBreedList) {
        int score = 0;

        if (preferredBreedList != null && !preferredBreedList.isEmpty() && pet.getBreed() != null) {
            if (preferredBreedList.contains(pet.getBreed())) {
                score += 30;
            }
        }

        if (preference.getMinAge() != null || preference.getMaxAge() != null) {
            Integer petAge = pet.getAge();
            if (petAge != null) {
                boolean ageMatch = true;
                if (preference.getMinAge() != null && petAge < preference.getMinAge()) {
                    ageMatch = false;
                }
                if (preference.getMaxAge() != null && petAge > preference.getMaxAge()) {
                    ageMatch = false;
                }
                if (ageMatch) {
                    score += 25;
                }
            }
        }

        if (preference.getPreferredGender() != null && !preference.getPreferredGender().isEmpty()) {
            if (preference.getPreferredGender().equals(pet.getGender())) {
                score += 20;
            }
        }

        if (preference.getPreferredHealth() != null && !preference.getPreferredHealth().isEmpty()) {
            if (preference.getPreferredHealth().equals(pet.getHealth())) {
                score += 25;
            }
        }

        return score;
    }

    private RecommendedPet createRecommendedPet(Pet pet, int score) {
        RecommendedPet rp = new RecommendedPet();
        rp.setId(pet.getId());
        rp.setName(pet.getName());
        rp.setBreed(pet.getBreed());
        rp.setAge(pet.getAge());
        rp.setGender(pet.getGender());
        rp.setHealth(pet.getHealth());
        rp.setAdoptStatus(pet.getAdoptStatus());
        rp.setPhoto(pet.getPhoto());
        rp.setDescription(pet.getDescription());
        rp.setCreateTime(pet.getCreateTime());
        rp.setMatchScore(score);
        rp.setMatchPercentage(score + "%");
        return rp;
    }
}
