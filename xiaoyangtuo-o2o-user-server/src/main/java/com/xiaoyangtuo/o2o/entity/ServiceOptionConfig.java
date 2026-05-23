package com.xiaoyangtuo.o2o.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
@TableName("service_option_config")
public class ServiceOptionConfig extends BaseEntity {

    @TableId(type = IdType.AUTO)
    private Long id;
    private Long serviceId;
    private String categoryType;
    private String optionKey;
    private String optionLabel;
    private String optionType;
    private String optionValues;
    private Integer required;
    private Integer sort;
}
