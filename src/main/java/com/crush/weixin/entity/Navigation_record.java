package com.crush.weixin.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;

public class Navigation_record implements Serializable {

    private static final long serialVersionUID = 1L;



    private String openid;
    private String adcode;       // 行政区划代码，如："370112"
    private String address;      // 详细地址，如："山大南路27号"
    private String district;     // 行政区，如："山东省济南市历城区"
    private String id;           // 唯一标识，如："B021306Q3G"
    private String location;     // 经纬度，如："117.060109,36.675668"
    private String name;         // 名称，如："山东大学(中心校区)"
    private String typecode;     // 类型代码，如："141201"
    private LocalDateTime updateTime;
    public String getOpenid() {
        return openid;
    }

    public void setOpenid(String openid) {
        this.openid = openid;
    }

   // 添加时间
    public LocalDateTime getupdateTime() {
        return updateTime;
    }

    public void setupdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }


    // Getter 和 Setter 方法
    public String getAdcode() {
        return adcode;
    }

    public void setAdcode(String adcode) {
        this.adcode = adcode;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }



    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTypecode() {
        return typecode;
    }

    public void setTypecode(String typecode) {
        this.typecode = typecode;
    }

    @Override
    public String toString() {
        return "Place{" +
                "adcode='" + adcode + '\'' +
                ", address='" + address + '\'' +

                ", district='" + district + '\'' +
                ", id='" + id + '\'' +
                ", location='" + location + '\'' +
                ", name='" + name + '\'' +
                ", typecode='" + typecode + '\'' +
                '}';
    }
}