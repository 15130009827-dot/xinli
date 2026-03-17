package com.design.controller;

import com.design.pojo.CourseInfo;
import com.design.pojo.MapResult;
import com.design.service.CourseService;
import com.design.user.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping("/findList")
    public MapResult findList(@RequestParam("name") String name, @RequestParam(value = "userId",required = false) String userId, @RequestParam(value = "currentPage",required = false) Integer currentPage, @RequestParam(value = "pageSize",required = false) Integer pageSize){
        return courseService.findList(name,userId,currentPage,pageSize);
    }

    @GetMapping("/getDetail")
    public MapResult getDetail(@RequestParam("id") String id){
        return courseService.getDetail(id);
    }

    @PostMapping("/save")
    public MapResult save(@RequestBody CourseInfo courseInfo){
        return courseService.save(courseInfo);
    }

    @PostMapping("/dels")
    public MapResult dels(@RequestBody List<CourseInfo> courseInfos){
        return courseService.dels(courseInfos);
    }
}
