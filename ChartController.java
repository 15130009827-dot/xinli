package com.design.controller;

import com.design.pojo.Chart;
import com.design.pojo.MapResult;
import com.design.service.ChartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chart")
public class ChartController {

    @Autowired
    private ChartService chartService;

    /**
     * @describe: 创建一个对话框
     * @params: [userd1, userd2]
     * @return: com.design.pojo.MapResult
     * @exception:
     **/
    @GetMapping("/createdDialog")
    public MapResult createdDialog(@RequestParam("userId1") String userd1,@RequestParam("userId2") String userd2,@RequestParam(value = "message",required = false) String message){
        return chartService.createdDialog(userd1,userd2,message);
    }

    /**
     * @describe: 获取用户的聊天对话框列表
     * @params: [userId]
     * @return: com.design.pojo.MapResult
     * @exception:
     **/
    @GetMapping("/getDialogs")
    public MapResult getDialogs(@RequestParam("userId") String userId) {
        return chartService.getDialogs(userId);
    }

    /** 获取某个对话框中的消息
     * @describe:
     * @params: [dialogId]
     * @return: com.design.pojo.MapResult
     * @exception:
     **/
    @GetMapping("/getCharts")
    public MapResult getCharts(@RequestParam("dialogId") String dialogId,@RequestParam("userId") String userId) {
        return chartService.getCharts(dialogId,userId);
    }

    /**
     * @describe: 添加一条聊天记录
     * @params: [chart]
     * @return: com.design.pojo.MapResult
     * @exception:
     **/
    @PostMapping("/addCharts")
    public MapResult addCharts(@RequestBody Chart chart) {
        return chartService.addCharts(chart);
    }

    /**
     * @describe: 用户1给用户2发送一条消息
     * @params: [userd1, userd2]
     * @return: com.design.pojo.MapResult
     * @exception:
     **/
    @GetMapping("/sendMessage")
    public MapResult sendMessage(@RequestParam("userId1") String userd1,@RequestParam("userId2") String userd2,@RequestParam(value = "message",required = false) String message){
        return chartService.sendMessage(userd1,userd2,message);
    }


}
