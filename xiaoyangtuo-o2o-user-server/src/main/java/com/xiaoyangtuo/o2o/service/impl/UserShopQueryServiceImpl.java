package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.service.UserShopQueryService;
import com.xiaoyangtuo.o2o.vo.ReviewVO;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import com.xiaoyangtuo.o2o.vo.ShopDetailVO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserShopQueryServiceImpl implements UserShopQueryService {

    private final ShopMapper shopMapper;
    private final MerchantMapper merchantMapper;
    private final ServiceItemMapper serviceItemMapper;
    private final UserDataSupport userDataSupport;

    public UserShopQueryServiceImpl(ShopMapper shopMapper, MerchantMapper merchantMapper,
                                    ServiceItemMapper serviceItemMapper, UserDataSupport userDataSupport) {
        this.shopMapper = shopMapper;
        this.merchantMapper = merchantMapper;
        this.serviceItemMapper = serviceItemMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    public ShopDetailVO getShopDetail(Long shopId) {
        Shop shop = userDataSupport.requireShop(shopId);
        Merchant merchant = userDataSupport.requireMerchant(shop.getMerchantId());
        ShopDetailVO vo = new ShopDetailVO();
        vo.setId(shop.getId());
        vo.setMerchantId(shop.getMerchantId());
        vo.setShopName(shop.getShopName());
        vo.setLogo(shop.getLogo());
        vo.setCover(shop.getCover());
        vo.setDescription(shop.getDescription());
        vo.setPhone(shop.getPhone());
        vo.setAddress(shop.getAddress());
        vo.setLongitude(shop.getLongitude());
        vo.setLatitude(shop.getLatitude());
        vo.setServiceArea(shop.getServiceArea());
        vo.setBusinessHours(shop.getBusinessHours());
        vo.setMainServices(userDataSupport.splitCsv(shop.getMainServices()));
        vo.setScore(shop.getScore());
        vo.setStatus(shop.getStatus());
        vo.setServices(getShopServices(shopId));
        vo.setReviews(getShopReviews(shopId));
        return vo;
    }

    @Override
    public List<ServiceListVO> getShopServices(Long shopId) {
        return serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                        .eq(ServiceItem::getShopId, shopId)
                        .eq(ServiceItem::getReviewStatus, "approved")
                        .eq(ServiceItem::getSaleStatus, "online")
                        .orderByDesc(ServiceItem::getSales))
                .stream()
                .map(userDataSupport::toServiceListVO)
                .toList();
    }

    @Override
    public List<ReviewVO> getShopReviews(Long shopId) {
        return userDataSupport.shopReviews(shopId);
    }
}
