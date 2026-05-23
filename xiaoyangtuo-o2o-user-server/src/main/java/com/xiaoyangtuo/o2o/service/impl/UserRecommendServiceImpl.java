package com.xiaoyangtuo.o2o.service.impl;

import com.xiaoyangtuo.o2o.entity.ServiceItem;
import com.xiaoyangtuo.o2o.service.UserRecommendService;
import com.xiaoyangtuo.o2o.vo.ServiceListVO;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class UserRecommendServiceImpl implements UserRecommendService {

    private final UserDataSupport userDataSupport;

    public UserRecommendServiceImpl(UserDataSupport userDataSupport) {
        this.userDataSupport = userDataSupport;
    }

    @Override
    public List<ServiceListVO> recommendServices(String type) {
        Comparator<ServiceItem> comparator = switch (type) {
            case "score" -> Comparator.comparing(ServiceItem::getScore).reversed();
            case "nearby" -> Comparator.comparing(ServiceItem::getDistance);
            case "new" -> Comparator.comparing(ServiceItem::getCreateTime).reversed();
            default -> Comparator.comparing(ServiceItem::getSales).reversed();
        };
        return userDataSupport.listVisibleServices()
                .stream()
                .sorted(comparator)
                .limit(8)
                .map(userDataSupport::toServiceListVO)
                .toList();
    }
}
