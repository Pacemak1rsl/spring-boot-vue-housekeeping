package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.MerchantAuditDTO;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.MerchantApply;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.MerchantApplyMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.mapper.ShopMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminMerchantAuditService;
import com.xiaoyangtuo.o2o.vo.AdminMerchantApplyVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class AdminMerchantAuditServiceImpl implements AdminMerchantAuditService {

    private final MerchantApplyMapper merchantApplyMapper;
    private final MerchantMapper merchantMapper;
    private final ShopMapper shopMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminMerchantAuditServiceImpl(MerchantApplyMapper merchantApplyMapper,
                                         MerchantMapper merchantMapper,
                                         ShopMapper shopMapper,
                                         AdminDataSupport adminDataSupport,
                                         AdminLogService adminLogService) {
        this.merchantApplyMapper = merchantApplyMapper;
        this.merchantMapper = merchantMapper;
        this.shopMapper = shopMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminMerchantApplyVO> list(String keyword, String status, long page, long size) {
        List<AdminMerchantApplyVO> records = merchantApplyMapper.selectList(new LambdaQueryWrapper<MerchantApply>()
                        .orderByDesc(MerchantApply::getCreateTime))
                .stream()
                .filter(item -> StringUtils.isBlank(keyword)
                        || StringUtils.contains(item.getShopName(), keyword)
                        || StringUtils.contains(item.getContactName(), keyword)
                        || StringUtils.contains(item.getPhone(), keyword)
                        || StringUtils.contains(item.getAccount(), keyword))
                .filter(item -> StringUtils.isBlank(status) || StringUtils.equals(item.getApplyStatus(), status))
                .map(adminDataSupport::toMerchantApplyVO)
                .toList();
        return adminDataSupport.paginate(records, page, size);
    }

    @Override
    public AdminMerchantApplyVO detail(Long id) {
        return adminDataSupport.toMerchantApplyVO(adminDataSupport.requireMerchantApply(id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void approve(Long id) {
        MerchantApply apply = adminDataSupport.requireMerchantApply(id);
        if (!Constants.AUDIT_PENDING.equals(apply.getApplyStatus())) {
            throw new BusinessException("Only pending applications can be approved");
        }
        long exists = merchantMapper.selectCount(new LambdaQueryWrapper<Merchant>().eq(Merchant::getAccount, apply.getAccount()));
        if (exists > 0) {
            throw new BusinessException("Merchant account already exists");
        }

        Merchant merchant = new Merchant();
        merchant.setAccount(apply.getAccount());
        merchant.setPassword(apply.getPassword());
        merchant.setMerchantName(StringUtils.defaultIfBlank(apply.getShopName(), apply.getContactName()));
        merchant.setContactName(apply.getContactName());
        merchant.setPhone(apply.getPhone());
        merchant.setAvatar(apply.getCoverImage());
        merchant.setStatus(Constants.MERCHANT_STATUS_NORMAL);
        merchant.setAuditStatus(Constants.AUDIT_APPROVED);
        merchantMapper.insert(merchant);

        Shop shop = new Shop();
        shop.setMerchantId(merchant.getId());
        shop.setShopName(apply.getShopName());
        shop.setLogo(apply.getCoverImage());
        shop.setCover(apply.getCoverImage());
        shop.setDescription(apply.getDescription());
        shop.setPhone(apply.getPhone());
        shop.setAddress(apply.getShopAddress());
        shop.setServiceArea(apply.getServiceArea());
        shop.setBusinessHours(apply.getBusinessHours());
        shop.setMainServices(apply.getMainServices());
        shop.setScore(BigDecimal.valueOf(5.0));
        shop.setStatus(Constants.SHOP_STATUS_OPEN);
        shopMapper.insert(shop);

        apply.setApplyStatus(Constants.AUDIT_APPROVED);
        apply.setRejectReason(null);
        merchantApplyMapper.updateById(apply);
        adminLogService.record("商家审核", "通过", "审核通过商家入驻: " + apply.getShopName(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void reject(Long id, MerchantAuditDTO dto) {
        MerchantApply apply = adminDataSupport.requireMerchantApply(id);
        if (!Constants.AUDIT_PENDING.equals(apply.getApplyStatus())) {
            throw new BusinessException("Only pending applications can be rejected");
        }
        if (StringUtils.isBlank(dto.getRejectReason())) {
            throw new BusinessException("Reject reason is required");
        }
        apply.setApplyStatus(Constants.AUDIT_REJECTED);
        apply.setRejectReason(dto.getRejectReason().trim());
        merchantApplyMapper.updateById(apply);
        adminLogService.record("商家审核", "驳回", "驳回商家入驻: " + apply.getShopName(), Constants.LOG_RESULT_SUCCESS);
    }
}
