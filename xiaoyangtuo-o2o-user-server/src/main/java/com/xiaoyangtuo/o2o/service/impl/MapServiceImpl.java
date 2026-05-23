package com.xiaoyangtuo.o2o.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.xiaoyangtuo.o2o.service.MapService;
import com.xiaoyangtuo.o2o.util.DistanceUtil;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class MapServiceImpl implements MapService {

    @Value("${amap.key}")
    private String amapKey;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public List<Map<String, Object>> search(String keyword) {
        if (keyword == null || keyword.isBlank()) {
            return new ArrayList<>();
        }
        String url = String.format(
                "https://restapi.amap.com/v3/place/text?key=%s&keywords=%s&offset=10&page=1&extensions=all",
                amapKey, keyword);
        try {
            String json = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(json);
            JsonNode pois = root.path("pois");
            List<Map<String, Object>> result = new ArrayList<>();
            if (pois.isArray()) {
                for (JsonNode poi : pois) {
                    Map<String, Object> item = new LinkedHashMap<>();
                    item.put("id", poi.path("id").asText(""));
                    item.put("name", poi.path("name").asText(""));
                    String address = poi.path("address").asText("");
                    String cityname = poi.path("cityname").asText("");
                    String adname = poi.path("adname").asText("");
                    item.put("fullAddress", cityname + adname + poi.path("name").asText(""));
                    item.put("address", address.isEmpty() ? cityname + adname : address);
                    String[] loc = poi.path("location").asText("0,0").split(",");
                    item.put("lng", new BigDecimal(loc[0]));
                    item.put("lat", new BigDecimal(loc[1]));
                    result.add(item);
                }
            }
            return result;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @Override
    public Map<String, Object> reverse(BigDecimal lng, BigDecimal lat) {
        String location = lng.toPlainString() + "," + lat.toPlainString();
        String url = String.format(
                "https://restapi.amap.com/v3/geocode/regeo?key=%s&location=%s&extensions=all",
                amapKey, location);
        try {
            String json = restTemplate.getForObject(url, String.class);
            JsonNode root = objectMapper.readTree(json);
            JsonNode regeocode = root.path("regeocode");
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("id", "reverse_" + System.currentTimeMillis());
            result.put("name", regeocode.path("formatted_address").asText(""));
            result.put("fullAddress", regeocode.path("formatted_address").asText(""));
            result.put("lng", lng);
            result.put("lat", lat);
            return result;
        } catch (Exception e) {
            Map<String, Object> result = new LinkedHashMap<>();
            result.put("id", "reverse_" + System.currentTimeMillis());
            result.put("name", "");
            result.put("fullAddress", "");
            result.put("lng", lng);
            result.put("lat", lat);
            return result;
        }
    }

    @Override
    public Map<String, Object> distance(BigDecimal fromLng, BigDecimal fromLat, BigDecimal toLng, BigDecimal toLat) {
        BigDecimal distance = DistanceUtil.distanceKm(fromLng.doubleValue(), fromLat.doubleValue(), toLng.doubleValue(), toLat.doubleValue());
        Map<String, Object> result = new LinkedHashMap<>();
        result.put("distanceKm", distance);
        return result;
    }
}
