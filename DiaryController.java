package com.design.controller;

import com.design.pojo.Diary;
import com.design.pojo.MapResult;
import com.design.service.DiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/diary")
public class DiaryController {

    @Autowired
    private DiaryService petService;

    @GetMapping("/findList")
    public MapResult findList(@RequestParam("userId") String userId, @RequestParam("currentPage") Integer currentPage, @RequestParam("pageSize") Integer pageSize){
        return petService.findList(userId,currentPage,pageSize);
    }

    @PostMapping("/save")
    public MapResult save(@RequestBody Diary diary){
        return petService.save(diary);
    }

    @PostMapping("/dels")
    public MapResult dels(@RequestBody List<Diary> diaries){
        return petService.dels(diaries);
    }



}
