package com.xiaoyangtuo.o2o.controller.common;

import com.xiaoyangtuo.o2o.common.Result;
import com.xiaoyangtuo.o2o.service.MapService;
import jakarta.validation.constraints.NotNull;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Validated
@RestController
@RequestMapping("/api/common/map")
public class MapController {

    private final MapService mapService;

    public MapController(MapService mapService) {
        this.mapService = mapService;
    }

    @GetMapping("/search")
    public Result<List<Map<String, Object>>> search(@RequestParam(defaultValue = "") String keyword) {
        return Result.success(mapService.search(keyword));
    }

    @GetMapping("/reverse")
    public Result<Map<String, Object>> reverse(@RequestParam("lng") @NotNull BigDecimal lng,
                                               @RequestParam("lat") @NotNull BigDecimal lat) {
        return Result.success(mapService.reverse(lng, lat));
    }

    @GetMapping("/distance")
    public Result<Map<String, Object>> distance(@RequestParam("fromLng") @NotNull BigDecimal fromLng,
                                                @RequestParam("fromLat") @NotNull BigDecimal fromLat,
                                                @RequestParam("toLng") @NotNull BigDecimal toLng,
                                                @RequestParam("toLat") @NotNull BigDecimal toLat) {
        return Result.success(mapService.distance(fromLng, fromLat, toLng, toLat));
    }
}
