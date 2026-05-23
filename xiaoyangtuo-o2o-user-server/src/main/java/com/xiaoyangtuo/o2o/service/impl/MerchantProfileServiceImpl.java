package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.dto.ChangePasswordDTO;
import com.xiaoyangtuo.o2o.dto.MerchantProfileUpdateDTO;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.service.MerchantProfileService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.MerchantProfileVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MerchantProfileServiceImpl implements MerchantProfileService {

    private final MerchantMapper merchantMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantProfileServiceImpl(MerchantMapper merchantMapper, MerchantDataSupport merchantDataSupport) {
        this.merchantMapper = merchantMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public MerchantProfileVO getProfile() {
        return merchantDataSupport.toMerchantProfileVO(merchantDataSupport.requireCurrentMerchant());
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantProfileVO updateProfile(MerchantProfileUpdateDTO dto) {
        Merchant merchant = merchantDataSupport.requireCurrentMerchant();
        if (StringUtils.isNotBlank(dto.getAccount()) && !StringUtils.equals(dto.getAccount(), merchant.getAccount())) {
            Merchant exists = merchantMapper.selectOne(new LambdaQueryWrapper<Merchant>()
                    .eq(Merchant::getAccount, dto.getAccount())
                    .ne(Merchant::getId, merchant.getId())
                    .last("limit 1"));
            if (exists != null) {
                throw new BusinessException("商家账号已存在");
            }
            merchant.setAccount(dto.getAccount().trim());
        }
        if (StringUtils.isNotBlank(dto.getMerchantName()) || StringUtils.isNotBlank(dto.getName())) {
            merchant.setMerchantName(StringUtils.defaultIfBlank(dto.getMerchantName(), dto.getName()).trim());
        }
        if (StringUtils.isNotBlank(dto.getContactName())) {
            merchant.setContactName(dto.getContactName().trim());
        }
        if (StringUtils.isNotBlank(dto.getPhone())) {
            merchant.setPhone(dto.getPhone().trim());
        }
        if (StringUtils.isNotBlank(dto.getAvatar())) {
            merchant.setAvatar(dto.getAvatar().trim());
        }
        merchantMapper.updateById(merchant);
        return merchantDataSupport.toMerchantProfileVO(merchant);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void changePassword(ChangePasswordDTO dto) {
        Merchant merchant = merchantDataSupport.requireCurrentMerchant();
        if (!PasswordUtil.matches(dto.getOldPassword(), merchant.getPassword())) {
            throw new BusinessException("旧密码不正确");
        }
        merchant.setPassword(PasswordUtil.encode(dto.getNewPassword()));
        merchantMapper.updateById(merchant);
    }
}
