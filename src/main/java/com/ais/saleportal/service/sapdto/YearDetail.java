package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**********************
 *  2022 AIS company  *
 **********************/
public class YearDetail {

    @JsonProperty("__metadata")
    private MetaData __metadata;
    @JsonProperty("Kunnr")
    private String Kunnr;
    @JsonProperty("Waerk")
    private String Waerk;
    @JsonProperty("YYear")
    private String YYear;
    @JsonProperty("YPreAmt")
    private String YPreAmt;
    @JsonProperty("YCurAmt")
    private String YCurAmt;

    public YearDetail() {
    }

    public YearDetail(MetaData __metadata, String kunnr, String waerk, String YYear, String YPreAmt, String YCurAmt) {
        this.__metadata = __metadata;
        Kunnr = kunnr;
        Waerk = waerk;
        this.YYear = YYear;
        this.YPreAmt = YPreAmt;
        this.YCurAmt = YCurAmt;
    }

    public MetaData get__metadata() {
        return __metadata;
    }

    public void set__metadata(MetaData __metadata) {
        this.__metadata = __metadata;
    }

    public String getKunnr() {
        return Kunnr;
    }

    public void setKunnr(String kunnr) {
        Kunnr = kunnr;
    }

    public String getWaerk() {
        return Waerk;
    }

    public void setWaerk(String waerk) {
        Waerk = waerk;
    }

    public String getYYear() {
        return YYear;
    }

    public void setYYear(String YYear) {
        this.YYear = YYear;
    }

    public String getYPreAmt() {
        return YPreAmt;
    }

    public void setYPreAmt(String YPreAmt) {
        this.YPreAmt = YPreAmt;
    }

    public String getYCurAmt() {
        return YCurAmt;
    }

    public void setYCurAmt(String YCurAmt) {
        this.YCurAmt = YCurAmt;
    }

    @Override
    public String toString() {
        return "YearDetail{" +
        "__metadata=" + __metadata +
        ", Kunnr='" + Kunnr + '\'' +
        ", Waerk='" + Waerk + '\'' +
        ", YYear='" + YYear + '\'' +
        ", YPreAmt='" + YPreAmt + '\'' +
        ", YCurAmt='" + YCurAmt + '\'' +
        '}';
    }
}
