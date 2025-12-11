package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

/**********************
 *  2022 AIS company  *
 **********************/
public class QuarterDetail {

    @JsonProperty("__metadata")
    private MetaData __metadata;
    @JsonProperty("Kunnr")
    private String Kunnr;
    @JsonProperty("Waerk")
    private String Waerk;
    @JsonProperty("QQuarter")
    private String QQuarter;
    @JsonProperty("QYear")
    private String QYear;
    @JsonProperty("QPreAmt")
    private String QPreAmt;
    @JsonProperty("QCurAmt")
    private String QCurAmt;

    public QuarterDetail() {
    }

    public QuarterDetail(MetaData __metadata, String kunnr, String waerk, String QQuarter, String QYear, String QPreAmt, String QCurAmt) {
        this.__metadata = __metadata;
        Kunnr = kunnr;
        Waerk = waerk;
        this.QQuarter = QQuarter;
        this.QYear = QYear;
        this.QPreAmt = QPreAmt;
        this.QCurAmt = QCurAmt;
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

    public String getQQuarter() {
        return QQuarter;
    }

    public void setQQuarter(String QQuarter) {
        this.QQuarter = QQuarter;
    }

    public String getQYear() {
        return QYear;
    }

    public void setQYear(String QYear) {
        this.QYear = QYear;
    }

    public String getQPreAmt() {
        return QPreAmt;
    }

    public void setQPreAmt(String QPreAmt) {
        this.QPreAmt = QPreAmt;
    }

    public String getQCurAmt() {
        return QCurAmt;
    }

    public void setQCurAmt(String QCurAmt) {
        this.QCurAmt = QCurAmt;
    }

    @Override
    public String toString() {
        return "QuarterDetail{" +
        "__metadata=" + __metadata +
        ", Kunnr='" + Kunnr + '\'' +
        ", Waerk='" + Waerk + '\'' +
        ", QQuarter='" + QQuarter + '\'' +
        ", QYear='" + QYear + '\'' +
        ", QPreAmt='" + QPreAmt + '\'' +
        ", QCurAmt='" + QCurAmt + '\'' +
        '}';
    }
}
