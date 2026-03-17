package com.design.controller;

import com.design.pojo.Community;
import com.design.pojo.Diary;
import com.design.pojo.MapResult;
import com.design.service.CommunityService;
import com.design.service.DiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/community")
public class CommunityController {

    @Autowired
    private CommunityService communityService;

    @GetMapping("/findList")
    public MapResult findList(@RequestParam(value = "keyword",required = false) String keyword,@RequestParam("userId") String userId, @RequestParam("currentPage") Integer currentPage, @RequestParam("pageSize") Integer pageSize){
        return communityService.findList(keyword,userId,currentPage,pageSize);
    }

    @GetMapping("/like")
    public MapResult like(@RequestParam("userId") String userId, @RequestParam("communityId") String communityId){
        return communityService.like(userId,communityId);
    }

    @GetMapping("/comment")
    public MapResult comment(@RequestParam("userId") String userId, @RequestParam("communityId") String communityId, @RequestParam("content") String content){
        return communityService.comment(userId,communityId,content);
    }

    @PostMapping("/save")
    public MapResult save(@RequestBody Community community){
        return communityService.save(community);
    }

    @PostMapping("/dels")
    public MapResult dels(@RequestBody List<Community> communitys){
        return communityService.dels(communitys);
    }

    @GetMapping("/stats")
    public MapResult stats(){
        return communityService.stats();
    }
    
}
