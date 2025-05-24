package com.crush.weixin.service.impl;

import cn.hutool.core.lang.UUID;
import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.crush.weixin.commons.Result;
import com.crush.weixin.entity.*;
import com.crush.weixin.mapper.WeixinMapper;
import com.crush.weixin.service.IWeixinService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author ywk
 * @since 2025-2-27
 */
@Slf4j
@Service
public class WeixinServiceImpl extends ServiceImpl<WeixinMapper, Weixin> implements IWeixinService {


    @Value("${weixin.appid}")
    private String appid;

    @Value("${weixin.secret}")
    private String secret;

    @Autowired
    StringRedisTemplate redisTemplate;



    @Autowired
    private WeixinMapper weixinMapper;


    @Override
    public String getSessionId(String code) {

        String url = "https://api.weixin.qq.com/sns/jscode2session?appid={0}&secret={1}&js_code={2}&grant_type=authorization_code";
        String replaceUrl = url.replace("{0}", appid).replace("{1}", secret).replace("{2}", code);
        String res = HttpUtil.get(replaceUrl);
        log.info("发送链接后获得的数据{}",res);
        JSONObject json = JSON.parseObject(res);

        String openid = json.getString("openid");
        String sessionKey = json.getString("session_key");
        Weixin user = weixinMapper.findByOpenid(openid);
        //用户是否已经注册
        if (user != null) {

        }
        else {
            System.out.println("自动注册");
        }

        return res;
/***
 * redis的相关使用暂时搁置
  */
//        String s = UUID.randomUUID().toString();
//        redisTemplate.opsForValue().set(RedisKey.WX_SESSION_ID + s, res);
//        return s;
    }



    /**
     * 测试请求
     *
     */
//    public static void main(String[] args) {
//        String url = "https://api.weixin.qq.com/sns/jscode2session?appid={0}&secret={1}&js_code={2}&grant_type=authorization_code";
//        String replaceUrl = url.replace("{0}", "wxf325a600d9d839bf").replace("{1}", "f7801c56297d3777fa3ac011817fadad").replace("{2}", "0c3QOq0w3yhgt43G4n0w3prK9o3QOq0M");
//        String res = HttpUtil.get(replaceUrl);
//        System.out.println(res);
//    }//{"session_key":"9sWJeP0P5dwJLNoGJVRdGQ==","openid":"oUeP862_HVjKiEVzR-AphucwPZFM"}




    public void saveUser(UserInitDTO dto) {
        Weixin weixin =  new Weixin();
        weixin.setAvatarUrl(dto.getAvatarUrl());
        weixin.setNickName(dto.getNickName());
        weixin.setOpenId(dto.getOpenid());
        Weixin user = weixinMapper.findByOpenid(weixin.getOpenId());
        //用户是否已经注册
        if (user != null) {
            System.out.println("已注册用户");//这里应该更新资料
            weixinMapper.update2ByOpenId(weixin);
        }
        else {
            weixinMapper.insert(weixin);
        }

    }

    public Weixin getWeixinByOpenId(String openId)
    {
        Weixin user = weixinMapper.findByOpenid(openId);
        return user;
    }

    public void updateWeixin(Weixin weixin)
    {
        weixinMapper.updateByOpenId(weixin);
    }
    public void saveShop(Shop shop)
    {
        weixinMapper.saveShop(shop);
    }
    public List<Shop> findShopByOpenid(String openId)
    {
        return weixinMapper.findShopByOpenid(openId);
    }
    public void deleteShopById(Integer id)
    {
        weixinMapper.deleteShopById(id);
    }
    public void record_navigation(Navigation_record navigation_record)
    {
        weixinMapper.record_navigation(navigation_record);
    }
    public List<Navigation_record> findNavigationRecordByOpenId(String openId)
    {
        return weixinMapper.findNavigationByOpenid(openId);
    }
}