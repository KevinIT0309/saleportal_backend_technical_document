package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class ProductionOrder {


    @JsonProperty("ORDER")
    private String ORDER;
    @JsonProperty("MATERIAL")
    private String MATERIAL;

    @JsonProperty("SECTION")
    private String SECTION;
    @JsonProperty("PRODUCT_BRAND")
    private String PRODUCT_BRAND;
    @JsonProperty("DRAWING_DESCRIPTION")
    private String DRAWING_DESCRIPTION;
    @JsonProperty("NGAY_SAN_XUAT")
    private String NGAY_SAN_XUAT;
    @JsonProperty("THOI_HAN_BAO_HANH")
    private String THOI_HAN_BAO_HANH;

    public ProductionOrder() {
    }

    public ProductionOrder(String ORDER, String MATERIAL, String SECTION, String PRODUCT_BRAND, String DRAWING_DESCRIPTION, String NGAY_SAN_XUAT, String THOI_HAN_BAO_HANH) {
        this.ORDER = ORDER;
        this.MATERIAL = MATERIAL;
        this.SECTION = SECTION;
        this.PRODUCT_BRAND = PRODUCT_BRAND;
        this.DRAWING_DESCRIPTION = DRAWING_DESCRIPTION;
        this.NGAY_SAN_XUAT = NGAY_SAN_XUAT;
        this.THOI_HAN_BAO_HANH = THOI_HAN_BAO_HANH;
    }

    public String getORDER() {
        return ORDER;
    }

    public void setORDER(String ORDER) {
        this.ORDER = ORDER;
    }

    public String getMATERIAL() {
        return MATERIAL;
    }

    public void setMATERIAL(String MATERIAL) {
        this.MATERIAL = MATERIAL;
    }

    public String getSECTION() {
        return SECTION;
    }

    public void setSECTION(String SECTION) {
        this.SECTION = SECTION;
    }

    public String getPRODUCT_BRAND() {
        return PRODUCT_BRAND;
    }

    public void setPRODUCT_BRAND(String PRODUCT_BRAND) {
        this.PRODUCT_BRAND = PRODUCT_BRAND;
    }

    public String getDRAWING_DESCRIPTION() {
        return DRAWING_DESCRIPTION;
    }

    public void setDRAWING_DESCRIPTION(String DRAWING_DESCRIPTION) {
        this.DRAWING_DESCRIPTION = DRAWING_DESCRIPTION;
    }

    public String getNGAY_SAN_XUAT() {
        return NGAY_SAN_XUAT;
    }

    public void setNGAY_SAN_XUAT(String NGAY_SAN_XUAT) {
        this.NGAY_SAN_XUAT = NGAY_SAN_XUAT;
    }

    public String getTHOI_HAN_BAO_HANH() {
        return THOI_HAN_BAO_HANH;
    }

    public void setTHOI_HAN_BAO_HANH(String THOI_HAN_BAO_HANH) {
        this.THOI_HAN_BAO_HANH = THOI_HAN_BAO_HANH;
    }

    @Override
    public String toString() {
        return "ProductionOrder{" +
                "ORDER='" + ORDER + '\'' +
                ", MATERIAL='" + MATERIAL + '\'' +
                ", PRODUCT_BRAND='" + PRODUCT_BRAND + '\'' +
                ", DRAWING_DESCRIPTION='" + DRAWING_DESCRIPTION + '\'' +
                ", NGAY_SAN_XUAT='" + NGAY_SAN_XUAT + '\'' +
                ", THOI_HAN_BAO_HANH='" + THOI_HAN_BAO_HANH + '\'' +
                '}';
    }
}
