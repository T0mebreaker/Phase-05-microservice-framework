package com.itheima.mp.domain.po;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@TableName("address")
public class Address {

    @TableId
    private Long id;


    private Long userId;


    private String province;


    private String city;


    private String town;


    private String mobile;


    private String street;


    private String contact;


    private Boolean isDefault;


    private String notes;
}
