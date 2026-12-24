package com.zincoid.controller;

import com.zincoid.pojo.Result;
import com.zincoid.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RequestMapping("/upload")
@RestController
public class UploadController
{
    @Autowired
    private AliyunOSSOperator ossOperator;

    // 本地磁盘存储
    // @PostMapping
    // public Result upload(String name, Integer age, MultipartFile file) throws IOException {
    //     log.info("[UploadController] 上传文件 - name={}, age={}, file={}", name, age, file.getOriginalFilename());
    //     File saveDir = new File("uploads").getAbsoluteFile();
    //     if (!saveDir.isDirectory() && !saveDir.mkdirs()) {
    //         throw new IOException("无法创建上传目录 " + saveDir);
    //     }
    //     String extension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
    //     String fileName = UUID.randomUUID() + extension;
    //     file.transferTo(new File(saveDir, fileName));
    //     return Result.success();
    // }

    // 阿里云OSS存储
    @PostMapping
    public Result upload(MultipartFile file) throws Exception {
        log.info("[UploadController] 上传文件 - file={}", file.getOriginalFilename());
        String url = ossOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("[UploadController] 上传成功 - url={}", url);
        return Result.success(url);
    }
}
