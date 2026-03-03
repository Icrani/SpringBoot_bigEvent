package com.yys.bigevent.controller;

import com.yys.bigevent.pojo.Result;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
public class FileUploadController {

    @PostMapping("/upload")
    public Result<String> upload(MultipartFile file) throws IOException {

        String originalFilename = file.getOriginalFilename();

        String uuid = UUID.randomUUID().toString()+originalFilename.substring(originalFilename.lastIndexOf("."));


        //把文件的内容存储到本地磁盘中
        file.transferTo(new File("E:\\1studyDemo\\IDEA\\Files\\spring-code\\big-event\\files\\" + uuid));

        String url = "http://localhost:8080/files/" + uuid;

        return Result.success(url);



    }

}
