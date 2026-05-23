package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.xiaoyangtuo.o2o.common.Constants;
import com.xiaoyangtuo.o2o.common.PageResult;
import com.xiaoyangtuo.o2o.dto.NoticeDTO;
import com.xiaoyangtuo.o2o.entity.Notice;
import com.xiaoyangtuo.o2o.mapper.NoticeMapper;
import com.xiaoyangtuo.o2o.service.AdminLogService;
import com.xiaoyangtuo.o2o.service.AdminNoticeService;
import com.xiaoyangtuo.o2o.vo.AdminNoticeVO;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AdminNoticeServiceImpl implements AdminNoticeService {

    private final NoticeMapper noticeMapper;
    private final AdminDataSupport adminDataSupport;
    private final AdminLogService adminLogService;

    public AdminNoticeServiceImpl(NoticeMapper noticeMapper,
                                  AdminDataSupport adminDataSupport,
                                  AdminLogService adminLogService) {
        this.noticeMapper = noticeMapper;
        this.adminDataSupport = adminDataSupport;
        this.adminLogService = adminLogService;
    }

    @Override
    public PageResult<AdminNoticeVO> list(String keyword, String position, String status, long page, long size) {
        List<AdminNoticeVO> records = noticeMapper.selectList(new LambdaQueryWrapper<Notice>()
                        .orderByDesc(Notice::getPublishTime))
                .stream()
                .filter(item -> StringUtils.isBlank(keyword) || StringUtils.contains(item.getTitle(), keyword) || StringUtils.contains(item.getContent(), keyword))
                .filter(item -> StringUtils.isBlank(position) || StringUtils.equals(item.getPosition(), position))
                .filter(item -> StringUtils.isBlank(status) || StringUtils.equals(item.getStatus(), status))
                .map(adminDataSupport::toNoticeVO)
                .toList();
        return adminDataSupport.paginate(records, page, size);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminNoticeVO create(NoticeDTO dto) {
        Notice entity = new Notice();
        entity.setTitle(dto.getTitle());
        entity.setContent(dto.getContent());
        entity.setPosition(StringUtils.defaultIfBlank(dto.getPosition(), Constants.NOTICE_POSITION_ALL));
        entity.setStatus(StringUtils.defaultIfBlank(dto.getStatus(), Constants.NOTICE_STATUS_ENABLED));
        entity.setPublishTime(dto.getPublishTime() == null ? LocalDateTime.now() : dto.getPublishTime());
        noticeMapper.insert(entity);
        adminLogService.record("公告管理", "新增", "新增公告: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toNoticeVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public AdminNoticeVO update(Long id, NoticeDTO dto) {
        Notice entity = adminDataSupport.requireNotice(id);
        entity.setTitle(dto.getTitle());
        entity.setContent(dto.getContent());
        entity.setPosition(dto.getPosition());
        entity.setStatus(dto.getStatus());
        entity.setPublishTime(dto.getPublishTime());
        noticeMapper.updateById(entity);
        adminLogService.record("公告管理", "编辑", "编辑公告: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
        return adminDataSupport.toNoticeVO(entity);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void enable(Long id) {
        Notice entity = adminDataSupport.requireNotice(id);
        entity.setStatus(Constants.NOTICE_STATUS_ENABLED);
        noticeMapper.updateById(entity);
        adminLogService.record("公告管理", "启用", "启用公告: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void disable(Long id) {
        Notice entity = adminDataSupport.requireNotice(id);
        entity.setStatus(Constants.NOTICE_STATUS_DISABLED);
        noticeMapper.updateById(entity);
        adminLogService.record("公告管理", "停用", "停用公告: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void delete(Long id) {
        Notice entity = adminDataSupport.requireNotice(id);
        noticeMapper.deleteById(id);
        adminLogService.record("公告管理", "删除", "删除公告: " + entity.getTitle(), Constants.LOG_RESULT_SUCCESS);
    }
}
