package com.example.blog.controller;

import com.example.blog.common.Result;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
public class UploadController {

    private static final String COVER_UPLOAD_DIR = "uploads/covers/";

    @PostMapping("/image")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file == null || file.isEmpty()) {
            return Result.error("文件不能为空");
        }

        try {
            String originalFilename = file.getOriginalFilename();
            if (originalFilename == null) {
                return Result.error("文件名无效");
            }

            String extension = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
            String[] allowedExtensions = {".jpg", ".jpeg", ".png", ".gif", ".webp"};

            boolean isAllowed = false;
            for (String ext : allowedExtensions) {
                if (extension.equals(ext)) {
                    isAllowed = true;
                    break;
                }
            }

            if (!isAllowed) {
                return Result.error("只支持 jpg、jpeg、png、gif、webp 格式的图片");
            }

            if (file.getSize() > 10 * 1024 * 1024) {
                return Result.error("文件大小不能超过10MB");
            }

            String fileName = UUID.randomUUID().toString() + extension;
            String uploadPath = System.getProperty("user.dir") + File.separator + COVER_UPLOAD_DIR;
            File uploadDir = new File(uploadPath);

            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }

            Path filePath = Paths.get(uploadPath + fileName);
            Files.write(filePath, file.getBytes());

            String imageUrl = "/uploads/covers/" + fileName;
            return Result.success(imageUrl);

        } catch (IOException e) {
            e.printStackTrace();
            return Result.error("上传失败：" + e.getMessage());
        }
    }
}