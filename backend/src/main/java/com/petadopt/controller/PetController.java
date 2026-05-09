package com.petadopt.controller;

import com.petadopt.entity.PageResult;
import com.petadopt.entity.Pet;
import com.petadopt.entity.Result;
import com.petadopt.service.PetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(value = "/pet", produces = "application/json;charset=UTF-8")
public class PetController {
    @Autowired
    private PetService petService;

    @GetMapping("/list")
    public Result<PageResult<Pet>> list(@RequestParam(required = false) String breed,
                                        @RequestParam(required = false) Integer adoptStatus,
                                        @RequestParam(defaultValue = "1") int page,
                                        @RequestParam(defaultValue = "10") int size) {
        return petService.list(breed, adoptStatus, page, size);
    }

    @GetMapping("/{id}")
    public Result<Pet> getById(@PathVariable Integer id) {
        return petService.getById(id);
    }

    @PostMapping("/add")
    public Result<Void> add(@RequestBody Pet pet) {
        return petService.add(pet);
    }

    @PutMapping("/update")
    public Result<Void> update(@RequestBody Pet pet) {
        return petService.update(pet);
    }

    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Integer id) {
        return petService.delete(id);
    }

    @PutMapping("/status/{id}")
    public Result<Void> updateStatus(@PathVariable Integer id, @RequestParam Integer status) {
        return petService.updateStatus(id, status);
    }

    @PostMapping("/upload")
    public Result<String> upload(@RequestParam("file") MultipartFile file, HttpServletRequest request) {
        if (file.isEmpty()) return Result.error("File is empty");
        try {
            String originalName = file.getOriginalFilename();
            String ext = originalName.substring(originalName.lastIndexOf("."));
            String newName = UUID.randomUUID().toString() + ext;
            String uploadPath = request.getServletContext().getRealPath("/uploads/");
            File dir = new File(uploadPath);
            if (!dir.exists()) dir.mkdirs();
            file.transferTo(new File(uploadPath + newName));
            return Result.success("/uploads/" + newName);
        } catch (Exception e) {
            return Result.error("Upload failed: " + e.getMessage());
        }
    }

    @GetMapping("/all")
    public Result<List<Pet>> all() {
        return petService.all();
    }
}
