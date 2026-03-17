package com.design.controller;

import com.design.pojo.Announcement;
import com.design.pojo.MapResult;
import com.design.service.AnnouncementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
* @describe: 旅游资讯
* @params:
* @return:
* @exception:
**/
@RestController
@RequestMapping("/accouncement")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @GetMapping("/listPageByAnnouncement")
    public MapResult listPageByAnnouncement(@RequestParam(value = "title",required = false) String title, @RequestParam(value = "status",required = false) String status, @RequestParam("currentPage") Integer currentPage, @RequestParam("pageSize") Integer pageSize) {
        return announcementService.listPageByAnnouncement(title,status,currentPage,pageSize);
    }

    /**
     * 发布公告
     * @param announcement
     * @return
     */
    @PostMapping("/push")
    public MapResult push(@RequestBody Announcement announcement) {
        return announcementService.push(announcement);
    }

    @GetMapping("/doPush")
    public MapResult doPush(@RequestParam("id") String id,@RequestParam("status") String status) {
        return announcementService.doPush(id,status);
    }

    @GetMapping("/del")
    public MapResult del(@RequestParam("id") String id) {
        return announcementService.del(id);
    }
}
