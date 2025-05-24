package com.crush.weixin.mapper;

import com.crush.weixin.entity.Navigation_record;
import com.crush.weixin.entity.Shop;
import com.crush.weixin.entity.Weixin;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author ywk
 * @since 2025.3.19
 */
@Mapper
public interface WeixinMapper extends BaseMapper<Weixin> {

        /**
         * 根据 openId 查询微信用户信息
         * @param openId 用户唯一标识
         * @return Weixin 对象，若不存在返回 null
         */
        Weixin findByOpenid(String openId);
        int insert(Weixin weixin);
        int update2ByOpenId(Weixin weixin);
        int updateByOpenId(Weixin weixin);
        int saveShop(Shop shop);
        List<Shop> findShopByOpenid(String openId);
        int deleteShopById(Integer id);
        int record_navigation(Navigation_record navigation_record);
        List<Navigation_record> findNavigationByOpenid(String openId);
}
