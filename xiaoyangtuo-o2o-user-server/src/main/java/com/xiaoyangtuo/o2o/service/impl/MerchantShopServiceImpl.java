package com.xiaoyangtuo.o2o.service.impl;

import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.ShopStatusDTO;
import com.xiaoyangtuo.o2o.dto.ShopUpdateDTO;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.service.MerchantShopService;
import com.xiaoyangtuo.o2o.vo.MerchantShopVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MerchantShopServiceImpl implements MerchantShopService {

    private final ShopMapper shopMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantShopServiceImpl(ShopMapper shopMapper, MerchantDataSupport merchantDataSupport) {
        this.shopMapper = shopMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public MerchantShopVO getShop() {
        Shop shop = merchantDataSupport.getCurrentShop();
        return shop == null ? null : merchantDataSupport.toMerchantShopVO(shop);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantShopVO updateShop(ShopUpdateDTO dto) {
        Shop shop = merchantDataSupport.requireCurrentShop();
        if (StringUtils.isNotBlank(dto.getShopName())) {
            shop.setShopName(dto.getShopName().trim());
        }
        if (StringUtils.isNotBlank(dto.getLogo())) {
            shop.setLogo(dto.getLogo().trim());
        }
        if (StringUtils.isNotBlank(dto.getCover())) {
            shop.setCover(dto.getCover().trim());
        }
        if (dto.getDescription() != null) {
            shop.setDescription(dto.getDescription());
        }
        if (StringUtils.isNotBlank(dto.getPhone())) {
            shop.setPhone(dto.getPhone().trim());
        }
        if (StringUtils.isNotBlank(dto.getAddress())) {
            shop.setAddress(dto.getAddress().trim());
        }
        if (dto.getLongitude() != null) {
            shop.setLongitude(dto.getLongitude());
        }
        if (dto.getLatitude() != null) {
            shop.setLatitude(dto.getLatitude());
        }
        if (dto.getServiceArea() != null) {
            shop.setServiceArea(dto.getServiceArea());
        }
        if (dto.getBusinessHours() != null) {
            shop.setBusinessHours(dto.getBusinessHours());
        }
        if (dto.getMainServices() != null) {
            shop.setMainServices(merchantDataSupport.joinCsv(dto.getMainServices()));
        }
        shopMapper.updateById(shop);
        return merchantDataSupport.toMerchantShopVO(shop);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantShopVO updateStatus(ShopStatusDTO dto) {
        Shop shop = merchantDataSupport.requireCurrentShop();
        String status = merchantDataSupport.normalizeShopStatus(dto.getStatus());
        if (Constants.SHOP_STATUS_DISABLED.equals(status)) {
            throw new BusinessException("商家不能自行设置店铺为禁用状态");
        }
        shop.setStatus(status);
        shopMapper.updateById(shop);
        return merchantDataSupport.toMerchantShopVO(shop);
    }
}
