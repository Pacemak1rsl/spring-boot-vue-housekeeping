package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.MerchantApplyDTO;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.MerchantApply;
import com.xiaoyangtuo.o2o.mapper.MerchantApplyMapper;
import com.xiaoyangtuo.o2o.mapper.MerchantMapper;
import com.xiaoyangtuo.o2o.service.MerchantApplyService;
import com.xiaoyangtuo.o2o.util.PasswordUtil;
import com.xiaoyangtuo.o2o.vo.MerchantApplyVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class MerchantApplyServiceImpl implements MerchantApplyService {

    private final MerchantMapper merchantMapper;
    private final MerchantApplyMapper merchantApplyMapper;

    public MerchantApplyServiceImpl(MerchantMapper merchantMapper, MerchantApplyMapper merchantApplyMapper) {
        this.merchantMapper = merchantMapper;
        this.merchantApplyMapper = merchantApplyMapper;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantApplyVO submit(MerchantApplyDTO dto) {
        String account = StringUtils.trimToEmpty(dto.getAccount());
        String phone = StringUtils.trimToEmpty(dto.getPhone());
        if (StringUtils.isBlank(account) || StringUtils.isBlank(dto.getPassword()) || StringUtils.isBlank(phone)) {
            throw new BusinessException("账号、密码和手机号不能为空");
        }

        Merchant merchant = merchantMapper.selectOne(new LambdaQueryWrapper<Merchant>()
                .eq(Merchant::getAccount, account)
                .last("limit 1"));
        if (merchant != null) {
            throw new BusinessException("该商家账号已存在");
        }

        MerchantApply pending = merchantApplyMapper.selectOne(new LambdaQueryWrapper<MerchantApply>()
                .eq(MerchantApply::getAccount, account)
                .eq(MerchantApply::getApplyStatus, Constants.MERCHANT_APPLY_PENDING)
                .last("limit 1"));
        if (pending != null) {
            throw new BusinessException("该账号已有待审核入驻申请");
        }

        MerchantApply apply = new MerchantApply();
        apply.setAccount(account);
        apply.setPassword(PasswordUtil.encode(dto.getPassword()));
        apply.setShopName(dto.getShopName());
        apply.setContactName(dto.getContactName());
        apply.setPhone(phone);
        apply.setMainServices(dto.getMainServices());
        apply.setShopAddress(dto.getShopAddress());
        apply.setServiceArea(dto.getServiceArea());
        apply.setBusinessHours(dto.getBusinessHours());
        apply.setDescription(dto.getDescription());
        apply.setLicenseImage(dto.getLicenseImage());
        apply.setIdCardImage(dto.getIdCardImage());
        apply.setCoverImage(dto.getCoverImage());
        apply.setApplyStatus(Constants.MERCHANT_APPLY_PENDING);
        merchantApplyMapper.insert(apply);
        return toApplyVO(apply, "入驻申请已提交，请等待管理员审核");
    }

    @Override
    public MerchantApplyVO getStatus(String account) {
        if (StringUtils.isBlank(account)) {
            throw new BusinessException("账号不能为空");
        }

        Merchant merchant = merchantMapper.selectOne(new LambdaQueryWrapper<Merchant>()
                .eq(Merchant::getAccount, account.trim())
                .last("limit 1"));
        if (merchant != null) {
            MerchantApplyVO vo = new MerchantApplyVO();
            vo.setAccount(merchant.getAccount());
            vo.setApplyStatus(merchant.getAuditStatus());
            vo.setStatus(merchant.getAuditStatus());
            vo.setMessage(Constants.MERCHANT_AUDIT_APPROVED.equals(merchant.getAuditStatus()) ? "商家已审核通过" : "商家审核中");
            return vo;
        }

        MerchantApply apply = merchantApplyMapper.selectOne(new LambdaQueryWrapper<MerchantApply>()
                .eq(MerchantApply::getAccount, account.trim())
                .orderByDesc(MerchantApply::getCreateTime)
                .last("limit 1"));
        if (apply == null) {
            throw new BusinessException("未查询到入驻申请记录");
        }
        return toApplyVO(apply, statusMessage(apply.getApplyStatus()));
    }

    private MerchantApplyVO toApplyVO(MerchantApply apply, String message) {
        MerchantApplyVO vo = new MerchantApplyVO();
        vo.setId(apply.getId());
        vo.setAccount(apply.getAccount());
        vo.setShopName(apply.getShopName());
        vo.setApplyStatus(apply.getApplyStatus());
        vo.setStatus(apply.getApplyStatus());
        vo.setRejectReason(apply.getRejectReason());
        vo.setMessage(message);
        vo.setCreateTime(apply.getCreateTime());
        return vo;
    }

    private String statusMessage(String status) {
        if (Constants.MERCHANT_APPLY_REJECTED.equals(status)) {
            return "申请已被驳回";
        }
        if (Constants.MERCHANT_APPLY_APPROVED.equals(status)) {
            return "申请已审核通过";
        }
        return "申请待审核";
    }
}
