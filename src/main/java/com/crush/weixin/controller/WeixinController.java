package com.crush.weixin.controller;


import com.crush.weixin.commons.Result;
import com.crush.weixin.entity.*;
import com.crush.weixin.service.IWeixinService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author ywk
 * @since 2025-2-27
 */
@Slf4j
@RestController
@RequestMapping("/weixin")
public class WeixinController {

    @Autowired
    IWeixinService weixinService;

    @GetMapping("/sessionId/{code}")
    public String getSessionId(@PathVariable("code") String code){
        return  weixinService.getSessionId(code);
    }


    @PostMapping("/init")
    public void init(@RequestBody UserInitDTO dto) {
        log.info("Received DTO: {}", dto);
        // 调用Service层处理业务逻辑
        weixinService.saveUser(dto);
    }

    @PostMapping("/edit-profile")
    public Weixin edit(@RequestBody String openid) {
        log.info("Received openid: {}", openid);
        // 调用Service层处理业务逻辑
        return  weixinService.getWeixinByOpenId(openid);
    }

    @PostMapping("/save-profile")
    public void save(@RequestBody Weixin weixin) {
        log.info("Received weixin: {}", weixin);
        // 调用Service层处理业务逻辑
        weixinService.updateWeixin(weixin);
    }
    //今日成功完成个人信息保存功能，与后端数据库成功连接！

    @PostMapping("/give-star")
    public void giveStar(@RequestBody Shop shop) {

        weixinService.saveShop(shop);
    }
    @PostMapping("/get-star-locations")
    public List<Shop> getStarLocations(@RequestBody Shop openid) {
        System.out.println("查收藏的id"+openid.getOpenid());
        List<Shop> starLocations = weixinService .findShopByOpenid(openid.getOpenid());
        return starLocations;
    }
    @PostMapping("/cancel-star")
    public void deleteStarLocation(@RequestBody Shop id) {
        weixinService.deleteShopById(id.getId());

    }
    @PostMapping("/record-navigation")
    public void record_navigation(@RequestBody Navigation_record navigation_record) {
        System.out.println("接收到的导航信息"+navigation_record);
        weixinService.record_navigation(navigation_record);
    }
    @PostMapping("/get-navigation-records")
    public List<Navigation_record> getNavigationRecords(@RequestBody String openid) {
        return weixinService.findNavigationRecordByOpenId(openid);
    }
}

