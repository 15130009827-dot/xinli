package com.design.common.controller;

import com.design.common.service.CommonService;
import com.design.pojo.MapResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/common")
public class CommonController {

    @Autowired
    private CommonService commonService;

    /**
     * @describe: 更换头像
     * @params: [file, request]
     * @return: com.design.pojo.MapResult
     * @exception:
     **/
    @PostMapping("/changeUserHeadImg")
    public MapResult changeUserHeadImg(MultipartFile file, HttpServletRequest request) {
        return commonService.changeUserHeadImg(file,request.getHeader("id"));
    }

    /**
     * 上传文件
     * @param file
     */
    @PostMapping("/uploadFile")
    public MapResult uploadFile(MultipartFile file) {
        return commonService.uploadFile(file);
    }

    /**
     * 上传视频
     * @param file
     * @return
     */
    @PostMapping("/uploadVedio")
    public MapResult uploadVedio(MultipartFile file) {
        return commonService.uploadVedio(file);
    }
}
