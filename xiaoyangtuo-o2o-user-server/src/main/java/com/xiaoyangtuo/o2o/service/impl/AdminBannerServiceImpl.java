package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.BannerDTO;
import com.xiaoyangtuo.o2o.entity.Banner;
import com.xiaoyangtuo.o2o.mapper.BannerMapper;
import com.xiaoyangtuo.o2o.service.AdminBannerService;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.vo.AdminBannerVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminBannerServiceImpl implements AdminBannerService {

    private final BannerMapper bannerMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminBannerServiceImpl(BannerMapper bannerMapper,
                                  AdminDataSupport adminDataSupport,
                                  AdminLogService adminLogService) {
        this.bannerMapper = bannerMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public List<AdminBannerVO> list(String status) {
        return bannerMapper.selectList(new LambdaQueryWrapper<Banner>().orderByAsc(Banner::getSort))
                .stream()
                .filter(item -> StringUtils.isBlank(status) || StringUtils.equals(item.getStatus(), status))
                .map(adminDataSupport::toBannerVO)
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminBannerVO create(BannerDTO dto) {
        Banner entity = new Banner();
        entity.setTitle(dto.getTitle());
        entity.setImage(dto.getImage());
        entity.setLinkUrl(dto.getLinkUrl());
        entity.setSort(dto.getSort() == null ? 1 : dto.getSort());
        entity.setStatus(StringUtils.defaultIfBlank(dto.getStatus(), Constants.BANNER_STATUS_ENABLED));
        bannerMapper.insert(entity);
        adminLogService.record("轮播图管理", "新增", "新增轮播图: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toBannerVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminBannerVO update(Long id, BannerDTO dto) {
        Banner entity = adminDataSupport.requireBanner(id);
        entity.setTitle(dto.getTitle());
        entity.setImage(dto.getImage());
        entity.setLinkUrl(dto.getLinkUrl());
        entity.setSort(dto.getSort());
        entity.setStatus(dto.getStatus());
        bannerMapper.updateById(entity);
        adminLogService.record("轮播图管理", "编辑", "编辑轮播图: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toBannerVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        Banner entity = adminDataSupport.requireBanner(id);
        entity.setStatus(Constants.BANNER_STATUS_ENABLED);
        bannerMapper.updateById(entity);
        adminLogService.record("轮播图管理", "启用", "启用轮播图: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disable(Long id) {
        Banner entity = adminDataSupport.requireBanner(id);
        entity.setStatus(Constants.BANNER_STATUS_DISABLED);
        bannerMapper.updateById(entity);
        adminLogService.record("轮播图管理", "停用", "停用轮播图: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        Banner entity = adminDataSupport.requireBanner(id);
        bannerMapper.deleteById(id);
        adminLogService.record("轮播图管理", "删除", "删除轮播图: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
    }
}
