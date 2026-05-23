package com.xiaoyangtuo.o2o.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.xiaoyangtuo.o2o.common.BusinessException;
import com.xiaoyangtuo.o2o.dto.AddressDTO;
import com.xiaoyangtuo.o2o.entity.UserAddress;
import com.xiaoyangtuo.o2o.mapper.UserAddressMapper;
import com.xiaoyangtuo.o2o.service.UserAddressService;
import com.xiaoyangtuo.o2o.vo.AddressVO;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserAddressServiceImpl implements UserAddressService {

    private final UserAddressMapper userAddressMapper;
    private final UserDataSupport userDataSupport;

    public UserAddressServiceImpl(UserAddressMapper userAddressMapper, UserDataSupport userDataSupport) {
        this.userAddressMapper = userAddressMapper;
        this.userDataSupport = userDataSupport;
    }

    @Override
    public List<AddressVO> list() {
        return listCurrentUserAddresses();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<AddressVO> save(AddressDTO dto) {
        Long userId = userDataSupport.currentUserId();
        if (Boolean.TRUE.equals(dto.getIsDefault())) {
            resetDefault(userId);
        }
        UserAddress address = new UserAddress();
        address.setUserId(userId);
        address.setContactName(dto.getContactName());
        address.setContactPhone(dto.getContactPhone());
        address.setArea(dto.getArea());
        address.setDetail(dto.getDetail());
        address.setDoorNo(dto.getDoorNo());
        address.setLongitude(dto.getLongitude());
        address.setLatitude(dto.getLatitude());
        address.setIsDefault(Boolean.TRUE.equals(dto.getIsDefault()) ? 1 : 0);
        address.setDeleted(0);
        userAddressMapper.insert(address);
        return listCurrentUserAddresses();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<AddressVO> update(Long id, AddressDTO dto) {
        Long userId = userDataSupport.currentUserId();
        UserAddress address = requireOwnedAddress(id, userId);
        if (Boolean.TRUE.equals(dto.getIsDefault())) {
            resetDefault(userId);
        }
        address.setContactName(dto.getContactName());
        address.setContactPhone(dto.getContactPhone());
        address.setArea(dto.getArea());
        address.setDetail(dto.getDetail());
        address.setDoorNo(dto.getDoorNo());
        address.setLongitude(dto.getLongitude());
        address.setLatitude(dto.getLatitude());
        address.setIsDefault(Boolean.TRUE.equals(dto.getIsDefault()) ? 1 : 0);
        address.setUpdateTime(LocalDateTime.now());
        userAddressMapper.updateById(address);
        return listCurrentUserAddresses();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<AddressVO> delete(Long id) {
        Long userId = userDataSupport.currentUserId();
        UserAddress address = requireOwnedAddress(id, userId);
        address.setDeleted(1);
        address.setUpdateTime(LocalDateTime.now());
        userAddressMapper.updateById(address);
        return listCurrentUserAddresses();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public List<AddressVO> setDefault(Long id) {
        Long userId = userDataSupport.currentUserId();
        UserAddress address = requireOwnedAddress(id, userId);
        resetDefault(userId);
        address.setIsDefault(1);
        address.setUpdateTime(LocalDateTime.now());
        userAddressMapper.updateById(address);
        return listCurrentUserAddresses();
    }

    private UserAddress requireOwnedAddress(Long id, Long userId) {
        UserAddress address = userAddressMapper.selectById(id);
        if (address == null || address.getDeleted() == 1 || !userId.equals(address.getUserId())) {
            throw new BusinessException("地址不存在或无权操作");
        }
        return address;
    }

    private void resetDefault(Long userId) {
        userAddressMapper.update(null, new LambdaUpdateWrapper<UserAddress>()
                .eq(UserAddress::getUserId, userId)
                .set(UserAddress::getIsDefault, 0));
    }

    private List<AddressVO> listCurrentUserAddresses() {
        Long userId = userDataSupport.currentUserId();
        return userAddressMapper.selectList(new LambdaQueryWrapper<UserAddress>()
                        .eq(UserAddress::getUserId, userId)
                        .orderByDesc(UserAddress::getIsDefault)
                        .orderByDesc(UserAddress::getUpdateTime))
                .stream()
                .map(userDataSupport::toAddressVO)
                .toList();
    }
}
