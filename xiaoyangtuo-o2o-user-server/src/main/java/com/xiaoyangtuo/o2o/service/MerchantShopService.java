package com.xiaoyangtuo.o2o.service;

import com.xiaoyangtuo.o2o.dto.ShopStatusDTO;
import com.xiaoyangtuo.o2o.dto.ShopUpdateDTO;
import com.xiaoyangtuo.o2o.vo.MerchantShopVO;

public interface MerchantShopService {

    MerchantShopVO getShop();

    MerchantShopVO updateShop(ShopUpdateDTO dto);

    MerchantShopVO updateStatus(ShopStatusDTO dto);
}
