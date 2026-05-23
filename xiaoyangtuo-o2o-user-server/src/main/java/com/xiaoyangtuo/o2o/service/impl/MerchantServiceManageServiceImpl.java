package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.MerchantServiceCreateDTO;
import com.xiaoyangtuo.o2o.dto.MerchantServiceUpdateDTO;
import com.xiaoyangtuo.o2o.entity.Merchant;
import com.xiaoyangtuo.o2o.entity.ServiceCategory;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.entity.Shop;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceOptionConfigMapper;
import com.xiaoyangtuo.o2o.service.MerchantServiceManageService;
import com.xiaoyangtuo.o2o.vo.MerchantServiceDetailVO;
import com.xiaoyangtuo.o2o.vo.MerchantServiceListVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

@Service
public class MerchantServiceManageServiceImpl implements MerchantServiceManageService {

    private final ServiceItemMapper serviceItemMapper;
    private final ServiceOptionConfigMapper serviceOptionConfigMapper;
    private final MerchantDataSupport merchantDataSupport;

    public MerchantServiceManageServiceImpl(ServiceItemMapper serviceItemMapper,
                                            ServiceOptionConfigMapper serviceOptionConfigMapper,
                                            MerchantDataSupport merchantDataSupport) {
        this.serviceItemMapper = serviceItemMapper;
        this.serviceOptionConfigMapper = serviceOptionConfigMapper;
        this.merchantDataSupport = merchantDataSupport;
    }

    @Override
    public List<MerchantServiceListVO> list(String keyword,
                                            Long categoryId,
                                            String categoryType,
                                            String reviewStatus,
                                            String saleStatus,
                                            String status,
                                            long page,
                                            long size) {
        Long merchantId = merchantDataSupport.currentMerchantId();
        List<MerchantServiceListVO> result = serviceItemMapper.selectList(new LambdaQueryWrapper<ServiceItem>()
                        .eq(ServiceItem::getMerchantId, merchantId))
                .stream()
                .filter(item -> StringUtils.isBlank(keyword) || StringUtils.contains(item.getName(), keyword))
                .filter(item -> categoryId == null || categoryId.equals(item.getCategoryId()))
                .filter(item -> StringUtils.isBlank(categoryType) || StringUtils.equals(item.getCategoryType(), categoryType))
                .filter(item -> StringUtils.isBlank(reviewStatus) || StringUtils.equals(item.getReviewStatus(), reviewStatus))
                .filter(item -> StringUtils.isBlank(saleStatus) || StringUtils.equals(item.getSaleStatus(), saleStatus))
                .filter(item -> StringUtils.isBlank(status) || StringUtils.equals(merchantDataSupport.resolveServiceDisplayStatus(item), status))
                .map(merchantDataSupport::toMerchantServiceListVO)
                .sorted(Comparator.comparing(MerchantServiceListVO::getUpdateTime, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                .toList();
        return paginate(result, page, size);
    }

    @Override
    public MerchantServiceDetailVO detail(Long id) {
        return merchantDataSupport.toMerchantServiceDetailVO(merchantDataSupport.requireServiceOwned(merchantDataSupport.currentMerchantId(), id));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantServiceDetailVO create(MerchantServiceCreateDTO dto) {
        return createInternal(dto, Boolean.TRUE.equals(dto.getSubmitReview()));
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantServiceDetailVO saveDraft(MerchantServiceCreateDTO dto) {
        return createInternal(dto, false);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantServiceDetailVO update(Long id, MerchantServiceUpdateDTO dto) {
        Long merchantId = merchantDataSupport.currentMerchantId();
        ServiceItem serviceItem = merchantDataSupport.requireServiceOwned(merchantId, id);
        Merchant merchant = merchantDataSupport.requireCurrentMerchant();
        merchantDataSupport.ensureMerchantCanOperate(merchant);
        Shop shop = merchantDataSupport.requireCurrentShop();
        merchantDataSupport.ensureShopCanPublish(shop);
        ServiceCategory category = merchantDataSupport.requireEnabledCategory(dto.getCategoryId(), dto.getCategoryType());

        fillServiceFields(serviceItem, dto, category, shop);
        if (Boolean.TRUE.equals(dto.getSubmitReview())) {
            serviceItem.setReviewStatus(Constants.SERVICE_REVIEW_PENDING);
            serviceItem.setSaleStatus(Constants.SERVICE_SALE_OFFLINE);
            serviceItem.setRejectReason(null);
        } else {
            serviceItem.setReviewStatus(Constants.SERVICE_REVIEW_DRAFT);
            serviceItem.setSaleStatus(Constants.SERVICE_SALE_OFFLINE);
        }
        serviceItemMapper.updateById(serviceItem);
        merchantDataSupport.replaceOptionConfigs(serviceItem.getId(), category.getCode(), dto.getOptionConfig(), dto.getOptionConfigs());
        return merchantDataSupport.toMerchantServiceDetailVO(serviceItem);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantServiceDetailVO submitReview(Long id) {
        ServiceItem serviceItem = merchantDataSupport.requireServiceOwned(merchantDataSupport.currentMerchantId(), id);
        if (!(Constants.SERVICE_REVIEW_DRAFT.equals(serviceItem.getReviewStatus())
                || Constants.SERVICE_REVIEW_REJECTED.equals(serviceItem.getReviewStatus())
                || Constants.SERVICE_SALE_OFFLINE.equals(serviceItem.getSaleStatus()))) {
            throw new BusinessException("当前服务状态不允许提交审核");
        }
        serviceItem.setReviewStatus(Constants.SERVICE_REVIEW_PENDING);
        serviceItem.setSaleStatus(Constants.SERVICE_SALE_OFFLINE);
        serviceItem.setRejectReason(null);
        serviceItemMapper.updateById(serviceItem);
        return merchantDataSupport.toMerchantServiceDetailVO(serviceItem);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantServiceDetailVO online(Long id) {
        ServiceItem serviceItem = merchantDataSupport.requireServiceOwned(merchantDataSupport.currentMerchantId(), id);
        if (!Constants.SERVICE_REVIEW_APPROVED.equals(serviceItem.getReviewStatus())) {
            throw new BusinessException("仅审核通过的服务才能上架");
        }
        serviceItem.setSaleStatus(Constants.SERVICE_SALE_ONLINE);
        serviceItemMapper.updateById(serviceItem);
        return merchantDataSupport.toMerchantServiceDetailVO(serviceItem);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public MerchantServiceDetailVO offline(Long id) {
        ServiceItem serviceItem = merchantDataSupport.requireServiceOwned(merchantDataSupport.currentMerchantId(), id);
        serviceItem.setSaleStatus(Constants.SERVICE_SALE_OFFLINE);
        serviceItemMapper.updateById(serviceItem);
        return merchantDataSupport.toMerchantServiceDetailVO(serviceItem);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        Long merchantId = merchantDataSupport.currentMerchantId();
        ServiceItem serviceItem = merchantDataSupport.requireServiceOwned(merchantId, id);
        if (merchantDataSupport.hasActiveOrdersForService(merchantId, id)) {
            throw new BusinessException("存在进行中订单的服务不允许删除");
        }
        serviceItemMapper.deleteById(serviceItem.getId());
        serviceOptionConfigMapper.delete(new LambdaQueryWrapper<com.xiaoyangtuo.o2o.entity.ServiceOptionConfig>()
                .eq(com.xiaoyangtuo.o2o.entity.ServiceOptionConfig::getServiceId, serviceItem.getId()));
    }

    @Override
    public Map<String, Object> options() {
        return merchantDataSupport.buildMerchantOptions(merchantDataSupport.currentMerchantId());
    }

    private MerchantServiceDetailVO createInternal(MerchantServiceCreateDTO dto, boolean submitReview) {
        Merchant merchant = merchantDataSupport.requireCurrentMerchant();
        merchantDataSupport.ensureMerchantCanOperate(merchant);
        Shop shop = merchantDataSupport.requireCurrentShop();
        merchantDataSupport.ensureShopCanPublish(shop);
        ServiceCategory category = merchantDataSupport.requireEnabledCategory(dto.getCategoryId(), dto.getCategoryType());

        ServiceItem serviceItem = new ServiceItem();
        serviceItem.setMerchantId(merchant.getId());
        serviceItem.setShopId(shop.getId());
        fillServiceFields(serviceItem, dto, category, shop);
        serviceItem.setReviewStatus(submitReview ? Constants.SERVICE_REVIEW_PENDING : Constants.SERVICE_REVIEW_DRAFT);
        serviceItem.setSaleStatus(Constants.SERVICE_SALE_OFFLINE);
        serviceItem.setRejectReason(null);
        serviceItem.setSales(0);
        serviceItem.setScore(java.math.BigDecimal.ZERO);
        serviceItemMapper.insert(serviceItem);
        merchantDataSupport.replaceOptionConfigs(serviceItem.getId(), category.getCode(), dto.getOptionConfig(), dto.getOptionConfigs());
        return merchantDataSupport.toMerchantServiceDetailVO(serviceItem);
    }

    private void fillServiceFields(ServiceItem serviceItem, MerchantServiceCreateDTO dto, ServiceCategory category, Shop shop) {
        serviceItem.setCategoryId(category.getId());
        serviceItem.setCategoryName(category.getName());
        serviceItem.setCategoryType(category.getCode());
        serviceItem.setName(StringUtils.trimToEmpty(dto.getName()));
        serviceItem.setCoverImage(dto.getCoverImage());
        serviceItem.setPrice(dto.getPrice());
        serviceItem.setOriginalPrice(dto.getOriginalPrice() == null ? dto.getPrice() : dto.getOriginalPrice());
        serviceItem.setDuration(dto.getDuration());
        serviceItem.setServiceArea(StringUtils.defaultIfBlank(dto.getServiceArea(), shop.getServiceArea()));
        serviceItem.setDescription(dto.getDescription());
        serviceItem.setDetail(dto.getDetails());
        serviceItem.setTags(merchantDataSupport.joinCsv(dto.getTags()));
        serviceItem.setProcessText(merchantDataSupport.joinLines(dto.getProcess()));
        serviceItem.setGuaranteeText(merchantDataSupport.joinLines(dto.getGuarantee()));
        serviceItem.setPrecautionsText(merchantDataSupport.joinLines(dto.getPrecautions()));
    }

    private <T> List<T> paginate(List<T> source, long page, long size) {
        if (source.isEmpty()) {
            return Collections.emptyList();
        }
        long safePage = Math.max(page, 1);
        long safeSize = size <= 0 ? source.size() : size;
        int from = (int) Math.min((safePage - 1) * safeSize, source.size());
        int to = (int) Math.min(from + safeSize, source.size());
        if (from >= to) {
            return Collections.emptyList();
        }
        return source.subList(from, to);
    }
}
