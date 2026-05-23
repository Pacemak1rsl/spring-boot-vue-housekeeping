package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.dto.CategoryDTO;
import com.xiaoyangtuo.o2o.entity.ServiceCategory;
import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.mapper.ServiceCategoryMapper;
import com.xiaoyangtuo.o2o.mapper.ServiceItemMapper;
import com.xiaoyangtuo.o2o.service.AdminCategoryService;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.vo.AdminCategoryVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class AdminCategoryServiceImpl implements AdminCategoryService {

    private final ServiceCategoryMapper serviceCategoryMapper;
    private final ServiceItemMapper serviceItemMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminCategoryServiceImpl(ServiceCategoryMapper serviceCategoryMapper,
                                    ServiceItemMapper serviceItemMapper,
                                    AdminDataSupport adminDataSupport,
                                    AdminLogService adminLogService) {
        this.serviceCategoryMapper = serviceCategoryMapper;
        this.serviceItemMapper = serviceItemMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public List<AdminCategoryVO> list(String keyword, String status) {
        return serviceCategoryMapper.selectList(new LambdaQueryWrapper<ServiceCategory>().orderByAsc(ServiceCategory::getSort))
                .stream()
                .filter(item -> StringUtils.isBlank(keyword) || StringUtils.contains(item.getName(), keyword))
                .filter(item -> StringUtils.isBlank(status) || StringUtils.equals(item.getStatus(), status))
                .map(adminDataSupport::toCategoryVO)
                .toList();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminCategoryVO create(CategoryDTO dto) {
        String code = StringUtils.defaultIfBlank(dto.getCode(), dto.getCategoryType());
        long exists = serviceCategoryMapper.selectCount(new LambdaQueryWrapper<ServiceCategory>().eq(ServiceCategory::getCode, code));
        if (exists > 0) {
            throw new BusinessException("Category code already exists");
        }
        ServiceCategory entity = new ServiceCategory();
        entity.setName(dto.getName());
        entity.setCode(code);
        entity.setIcon(dto.getIcon());
        entity.setImage(dto.getImage());
        entity.setDescription(dto.getDescription());
        entity.setSort(dto.getSort());
        entity.setStatus(StringUtils.defaultIfBlank(dto.getStatus(), Constants.CATEGORY_ENABLED));
        serviceCategoryMapper.insert(entity);
        adminLogService.record("分类管理", "新增", "新增分类: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toCategoryVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminCategoryVO update(Long id, CategoryDTO dto) {
        ServiceCategory entity = adminDataSupport.requireCategory(id);
        String code = StringUtils.defaultIfBlank(dto.getCode(), dto.getCategoryType());
        long exists = serviceCategoryMapper.selectCount(new LambdaQueryWrapper<ServiceCategory>()
                .eq(ServiceCategory::getCode, code)
                .ne(ServiceCategory::getId, id));
        if (exists > 0) {
            throw new BusinessException("Category code already exists");
        }
        entity.setName(dto.getName());
        entity.setCode(code);
        entity.setIcon(dto.getIcon());
        entity.setImage(dto.getImage());
        entity.setDescription(dto.getDescription());
        entity.setSort(dto.getSort());
        if (StringUtils.isNotBlank(dto.getStatus())) {
            entity.setStatus(dto.getStatus());
        }
        serviceCategoryMapper.updateById(entity);
        adminLogService.record("分类管理", "编辑", "编辑分类: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toCategoryVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        ServiceCategory entity = adminDataSupport.requireCategory(id);
        entity.setStatus(Constants.CATEGORY_ENABLED);
        serviceCategoryMapper.updateById(entity);
        adminLogService.record("分类管理", "启用", "启用分类: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disable(Long id) {
        ServiceCategory entity = adminDataSupport.requireCategory(id);
        entity.setStatus(Constants.CATEGORY_DISABLED);
        serviceCategoryMapper.updateById(entity);
        adminLogService.record("分类管理", "禁用", "禁用分类: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        ServiceCategory entity = adminDataSupport.requireCategory(id);
        long linkedCount = serviceItemMapper.selectCount(new LambdaQueryWrapper<ServiceItem>().eq(ServiceItem::getCategoryId, id));
        if (linkedCount > 0) {
            throw new BusinessException("Category has related services and cannot be deleted");
        }
        serviceCategoryMapper.deleteById(id);
        adminLogService.record("分类管理", "删除", "删除分类: " + entity.getName(), Constants.LOG_RESULT_SUCCESS);
    }
}
