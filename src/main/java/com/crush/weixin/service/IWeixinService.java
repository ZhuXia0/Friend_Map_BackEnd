package com.crush.weixin.service;

import com.crush.weixin.commons.Result;
import com.crush.weixin.entity.*;
import com.baomidou.mybatisplus.extension.service.IService;


import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author ywk
 * @since 2025.3.30
 */
public interface IWeixinService extends IService<Weixin> {

    String getSessionId(String code);


    void saveUser(UserInitDTO dto);

    Weixin getWeixinByOpenId(String openId);

    void updateWeixin(Weixin weixin);

    void saveShop(Shop shop);

    List<Shop> findShopByOpenid(String openId);

    void deleteShopById(Integer id);

    void record_navigation(Navigation_record navigation_record);

    List<Navigation_record> findNavigationRecordByOpenId(String openId);
}
