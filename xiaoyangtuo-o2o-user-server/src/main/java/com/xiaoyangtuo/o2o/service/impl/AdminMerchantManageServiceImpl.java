package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.MerchantQueryDTO;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminMerchantManageService;
import com.xiaoyangtuo.o2o.vo.AdminMerchantVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminMerchantManageServiceImpl implements AdminMerchantManageService {

    private final MerchantMapper merchantMapper;
    private final ShopMapper shopMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminMerchantManageServiceImpl(MerchantMapper merchantMapper,
                                          ShopMapper shopMapper,
                                          AdminDataSupport adminDataSupport,
                                          AdminLogService adminLogService) {
        this.merchantMapper = merchantMapper;
        this.shopMapper = shopMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminMerchantVO> list(MerchantQueryDTO dto) {
        List<AdminMerchantVO> records = merchantMapper.selectList(new LambdaQueryWrapper<Merchant>()
                        .orderByDesc(Merchant::getCreateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(dto.getKeyword())
                        || StringUtils.contains(item.getAccount(), dto.getKeyword())
                        || StringUtils.contains(item.getMerchantName(), dto.getKeyword())
                        || StringUtils.contains(item.getPhone(), dto.getKeyword()))
                .filter(item -> StringUtils.isBlank(dto.getStatus())
                        || StringUtils.equals(adminDataSupport.toFrontendEnableStatus(item.getStatus()), dto.getStatus()))
                .filter(item -> StringUtils.isBlank(dto.getAuditStatus()) || StringUtils.equals(item.getAuditStatus(), dto.getAuditStatus()))
                .map(adminDataSupport::toMerchantVO)
                .toList();
        return adminDataSupport.paginate(records, dto.getPage(), dto.getSize());
    }

    @Override
    public AdminMerchantVO detail(Long id) {
        return adminDataSupport.toMerchantVO(adminDataSupport.requireMerchant(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        Merchant merchant = adminDataSupport.requireMerchant(id);
        merchant.setStatus(Constants.MERCHANT_STATUS_NORMAL);
        merchantMapper.updateById(merchant);
        Shop shop = shopMapper.selectOne(new LambdaQueryWrapper<Shop>().eq(Shop::getMerchantId, merchant.getId()).last("limit 1"));
        if (shop != null && Constants.SHOP_STATUS_DISABLED.equals(shop.getStatus())) {
            shop.setStatus(Constants.SHOP_STATUS_OPEN);
            shopMapper.updateById(shop);
        }
        adminLogService.record("商家管理", "启用", "启用商家: " + merchant.getMerchantName(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disable(Long id) {
        Merchant merchant = adminDataSupport.requireMerchant(id);
        merchant.setStatus(Constants.MERCHANT_STATUS_DISABLED);
        merchantMapper.updateById(merchant);
        Shop shop = shopMapper.selectOne(new LambdaQueryWrapper<Shop>().eq(Shop::getMerchantId, merchant.getId()).last("limit 1"));
        if (shop != null) {
            shop.setStatus(Constants.SHOP_STATUS_DISABLED);
            shopMapper.updateById(shop);
        }
        adminLogService.record("商家管理", "禁用", "禁用商家: " + merchant.getMerchantName(), Constants.LOG_RESULT_SUCCESS);
    }
}
