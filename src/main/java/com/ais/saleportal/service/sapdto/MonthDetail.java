package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**********************
 *  2022 AIS company  *
 **********************/
public class MonthDetail {

    @JsonProperty("__metadata")
    private MetaData __metadata;
    @JsonProperty("Kunnr")
    private String Kunnr;
    @JsonProperty("Waerk")
    private String Waerk;
    @JsonProperty("MMon")
    private String MMon;
    @JsonProperty("MYear")
    private String MYear;
    @JsonProperty("MPreAmt")
    private String MPreAmt;
    @JsonProperty("MCurAmt")
    private String MCurAmt;

    public MonthDetail() {
    }

    public MonthDetail(MetaData __metadata, String kunnr, String waerk, String MMon, String MYear, String MPreAmt, String MCurAmt) {
        this.__metadata = __metadata;
        Kunnr = kunnr;
        Waerk = waerk;
        this.MMon = MMon;
        this.MYear = MYear;
        this.MPreAmt = MPreAmt;
        this.MCurAmt = MCurAmt;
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

    public String getMMon() {
        return MMon;
    }

    public void setMMon(String MMon) {
        this.MMon = MMon;
    }

    public String getMYear() {
        return MYear;
    }

    public void setMYear(String MYear) {
        this.MYear = MYear;
    }

    public String getMPreAmt() {
        return MPreAmt;
    }

    public void setMPreAmt(String MPreAmt) {
        this.MPreAmt = MPreAmt;
    }

    public String getMCurAmt() {
        return MCurAmt;
    }

    public void setMCurAmt(String MCurAmt) {
        this.MCurAmt = MCurAmt;
    }

    @Override
    public String toString() {
        return "MonthDetail{" +
        "__metadata=" + __metadata +
        ", Kunnr='" + Kunnr + '\'' +
        ", Waerk='" + Waerk + '\'' +
        ", MMon='" + MMon + '\'' +
        ", MYear='" + MYear + '\'' +
        ", MPreAmt='" + MPreAmt + '\'' +
        ", MCurAmt='" + MCurAmt + '\'' +
        '}';
    }
}
