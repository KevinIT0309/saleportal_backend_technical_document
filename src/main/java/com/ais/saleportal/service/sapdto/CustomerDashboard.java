package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2022 AIS company  *
 **********************/
public class CustomerDashboard {
    @JsonProperty("d")
    private Data d;

    public CustomerDashboard(){}

    public CustomerDashboard(Data d){this.d = d;}

    public Data getData(){
        return this.d;
    }
    public void setData(Data d){
        this.d = d;
    }

    public static class Data {

        @JsonProperty("__metadata")
        private MetaData __metadata;

        // Revenue information
        @JsonProperty("Kunnr")
        private String Kunnr;
        @JsonProperty("Monamt")
        private String Monamt;
        @JsonProperty("Monhwaer")
        private String Monhwaer;
        @JsonProperty("Quaamt")
        private String Quaamt;
        @JsonProperty("Quahwaer")
        private String Quahwaer;
        @JsonProperty("Yeaamt")
        private String Yeaamt;
        @JsonProperty("Yeahwaer")
        private String Yeahwaer;
        @JsonProperty("MonamtTarget")
        private String MonamtTarget;
        @JsonProperty("QuaamtTarget")
        private String QuaamtTarget;
        @JsonProperty("YeaamtTarget")
        private String YeaamtTarget;
        @JsonProperty("PerMonth")
        private String PerMonth;
        @JsonProperty("PerQua")
        private String PerQua;
        @JsonProperty("PerYear")
        private String PerYear;
        @JsonProperty("Totalamt")
        private String Totalamt;
        @JsonProperty("TotalSo")
        private String TotalSo;
        @JsonProperty("TotalRevenue")
        private String TotalRevenue;

        // Debt information
        @JsonProperty("TotalReceiable")
        private String TotalReceiable;
        @JsonProperty("Intime")
        private String Intime;
        @JsonProperty("Less30")
        private String Less30;
        @JsonProperty("Less90")
        private String Less90;
        @JsonProperty("More90")
        private String More90;

        @JsonProperty("VolumeMonth")
        private String VolumeMonth;

        @JsonProperty("VolumeQuarter")
        private String VolumeQuarter;

        @JsonProperty("VolumeYear")
        private String VolumeYear;

        @JsonProperty("VMonthTarget")
        private String VMonthTarget;

        @JsonProperty("VQuarterTarget")
        private String VQuarterTarget;

        @JsonProperty("VYearTarget")
        private String VYearTarget;

        @JsonProperty("VPerMonth")
        private String VPerMonth;

        @JsonProperty("VPerQuarter")
        private String VPerQuarter;

        @JsonProperty("VPerYear")
        private String VPerYear;

        @JsonProperty("MonthDetailsSet")
        private MonthDetailsSet MonthDetailsSet;
        @JsonProperty("QuarterDetailsSet")
        private QuarterDetailsSet QuarterDetailsSet;
        @JsonProperty("YearDetailsSet")
        private YearDetailsSet YearDetailsSet;

        public Data() {
        }

        public Data(MetaData __metadata, String kunnr, String monamt, String monhwaer, String quaamt, String quahwaer, String yeaamt, String yeahwaer, String monamtTarget, String quaamtTarget, String yeaamtTarget, String perMonth, String perQua, String perYear, String totalamt, String totalSo, String totalRevenue, String totalReceiable, String intime, String less30, String less90, String more90, String volumeMonth, String volumeQuarter, String volumeYear, String VMonthTarget, String VQuarterTarget, String VYearTarget, String VPerMonth, String VPerQuarter, String VPerYear, Data.MonthDetailsSet monthDetailsSet, Data.QuarterDetailsSet quarterDetailsSet, Data.YearDetailsSet yearDetailsSet) {
            this.__metadata = __metadata;
            Kunnr = kunnr;
            Monamt = monamt;
            Monhwaer = monhwaer;
            Quaamt = quaamt;
            Quahwaer = quahwaer;
            Yeaamt = yeaamt;
            Yeahwaer = yeahwaer;
            MonamtTarget = monamtTarget;
            QuaamtTarget = quaamtTarget;
            YeaamtTarget = yeaamtTarget;
            PerMonth = perMonth;
            PerQua = perQua;
            PerYear = perYear;
            Totalamt = totalamt;
            TotalSo = totalSo;
            TotalRevenue = totalRevenue;
            TotalReceiable = totalReceiable;
            Intime = intime;
            Less30 = less30;
            Less90 = less90;
            More90 = more90;
            VolumeMonth = volumeMonth;
            VolumeQuarter = volumeQuarter;
            VolumeYear = volumeYear;
            this.VMonthTarget = VMonthTarget;
            this.VQuarterTarget = VQuarterTarget;
            this.VYearTarget = VYearTarget;
            this.VPerMonth = VPerMonth;
            this.VPerQuarter = VPerQuarter;
            this.VPerYear = VPerYear;
            MonthDetailsSet = monthDetailsSet;
            QuarterDetailsSet = quarterDetailsSet;
            YearDetailsSet = yearDetailsSet;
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

        public String getMonamt() {
            return Monamt;
        }

        public void setMonamt(String monamt) {
            Monamt = monamt;
        }

        public String getMonhwaer() {
            return Monhwaer;
        }

        public void setMonhwaer(String monhwaer) {
            Monhwaer = monhwaer;
        }

        public String getQuaamt() {
            return Quaamt;
        }

        public void setQuaamt(String quaamt) {
            Quaamt = quaamt;
        }

        public String getQuahwaer() {
            return Quahwaer;
        }

        public void setQuahwaer(String quahwaer) {
            Quahwaer = quahwaer;
        }

        public String getYeaamt() {
            return Yeaamt;
        }

        public void setYeaamt(String yeaamt) {
            Yeaamt = yeaamt;
        }

        public String getYeahwaer() {
            return Yeahwaer;
        }

        public void setYeahwaer(String yeahwaer) {
            Yeahwaer = yeahwaer;
        }

        public String getMonamtTarget() {
            return MonamtTarget;
        }

        public void setMonamtTarget(String monamtTarget) {
            MonamtTarget = monamtTarget;
        }

        public String getQuaamtTarget() {
            return QuaamtTarget;
        }

        public void setQuaamtTarget(String quaamtTarget) {
            QuaamtTarget = quaamtTarget;
        }

        public String getYeaamtTarget() {
            return YeaamtTarget;
        }

        public void setYeaamtTarget(String yeaamtTarget) {
            YeaamtTarget = yeaamtTarget;
        }

        public String getPerMonth() {
            return PerMonth;
        }

        public void setPerMonth(String perMonth) {
            PerMonth = perMonth;
        }

        public String getPerQua() {
            return PerQua;
        }

        public void setPerQua(String perQua) {
            PerQua = perQua;
        }

        public String getPerYear() {
            return PerYear;
        }

        public void setPerYear(String perYear) {
            PerYear = perYear;
        }

        public String getTotalamt() {
            return Totalamt;
        }

        public void setTotalamt(String totalamt) {
            Totalamt = totalamt;
        }

        public String getTotalSo() {
            return TotalSo;
        }

        public void setTotalSo(String totalSo) {
            TotalSo = totalSo;
        }

        public String getTotalRevenue() {
            return TotalRevenue;
        }

        public void setTotalRevenue(String totalRevenue) {
            TotalRevenue = totalRevenue;
        }

        public String getTotalReceiable() {
            return TotalReceiable;
        }

        public void setTotalReceiable(String totalReceiable) {
            TotalReceiable = totalReceiable;
        }

        public String getIntime() {
            return Intime;
        }

        public void setIntime(String intime) {
            Intime = intime;
        }

        public String getLess30() {
            return Less30;
        }

        public void setLess30(String less30) {
            Less30 = less30;
        }

        public String getLess90() {
            return Less90;
        }

        public void setLess90(String less90) {
            Less90 = less90;
        }

        public String getMore90() {
            return More90;
        }

        public void setMore90(String more90) {
            More90 = more90;
        }

        public String getVolumeMonth() {
            return VolumeMonth;
        }

        public void setVolumeMonth(String volumeMonth) {
            VolumeMonth = volumeMonth;
        }

        public String getVolumeQuarter() {
            return VolumeQuarter;
        }

        public void setVolumeQuarter(String volumeQuarter) {
            VolumeQuarter = volumeQuarter;
        }

        public String getVolumeYear() {
            return VolumeYear;
        }

        public void setVolumeYear(String volumeYear) {
            VolumeYear = volumeYear;
        }

        public String getVMonthTarget() {
            return VMonthTarget;
        }

        public void setVMonthTarget(String VMonthTarget) {
            this.VMonthTarget = VMonthTarget;
        }

        public String getVQuarterTarget() {
            return VQuarterTarget;
        }

        public void setVQuarterTarget(String VQuarterTarget) {
            this.VQuarterTarget = VQuarterTarget;
        }

        public String getVYearTarget() {
            return VYearTarget;
        }

        public void setVYearTarget(String VYearTarget) {
            this.VYearTarget = VYearTarget;
        }

        public String getVPerMonth() {
            return VPerMonth;
        }

        public void setVPerMonth(String VPerMonth) {
            this.VPerMonth = VPerMonth;
        }

        public String getVPerQuarter() {
            return VPerQuarter;
        }

        public void setVPerQuarter(String VPerQuarter) {
            this.VPerQuarter = VPerQuarter;
        }

        public String getVPerYear() {
            return VPerYear;
        }

        public void setVPerYear(String VPerYear) {
            this.VPerYear = VPerYear;
        }

        public Data.MonthDetailsSet getMonthDetailsSet() {
            return MonthDetailsSet;
        }

        public void setMonthDetailsSet(Data.MonthDetailsSet monthDetailsSet) {
            MonthDetailsSet = monthDetailsSet;
        }

        public Data.QuarterDetailsSet getQuarterDetailsSet() {
            return QuarterDetailsSet;
        }

        public void setQuarterDetailsSet(Data.QuarterDetailsSet quarterDetailsSet) {
            QuarterDetailsSet = quarterDetailsSet;
        }

        public Data.YearDetailsSet getYearDetailsSet() {
            return YearDetailsSet;
        }

        public void setYearDetailsSet(Data.YearDetailsSet yearDetailsSet) {
            YearDetailsSet = yearDetailsSet;
        }

        @Override
        public String toString() {
            return "Data{" +
                    "__metadata=" + __metadata +
                    ", Kunnr='" + Kunnr + '\'' +
                    ", Monamt='" + Monamt + '\'' +
                    ", Monhwaer='" + Monhwaer + '\'' +
                    ", Quaamt='" + Quaamt + '\'' +
                    ", Quahwaer='" + Quahwaer + '\'' +
                    ", Yeaamt='" + Yeaamt + '\'' +
                    ", Yeahwaer='" + Yeahwaer + '\'' +
                    ", MonamtTarget='" + MonamtTarget + '\'' +
                    ", QuaamtTarget='" + QuaamtTarget + '\'' +
                    ", YeaamtTarget='" + YeaamtTarget + '\'' +
                    ", PerMonth='" + PerMonth + '\'' +
                    ", PerQua='" + PerQua + '\'' +
                    ", PerYear='" + PerYear + '\'' +
                    ", Totalamt='" + Totalamt + '\'' +
                    ", TotalSo='" + TotalSo + '\'' +
                    ", TotalRevenue='" + TotalRevenue + '\'' +
                    ", TotalReceiable='" + TotalReceiable + '\'' +
                    ", Intime='" + Intime + '\'' +
                    ", Less30='" + Less30 + '\'' +
                    ", Less90='" + Less90 + '\'' +
                    ", More90='" + More90 + '\'' +
                    ", VolumeMonth='" + VolumeMonth + '\'' +
                    ", VolumeQuarter='" + VolumeQuarter + '\'' +
                    ", VolumeYear='" + VolumeYear + '\'' +
                    ", VMonthTarget='" + VMonthTarget + '\'' +
                    ", VQuarterTarget='" + VQuarterTarget + '\'' +
                    ", VYearTarget='" + VYearTarget + '\'' +
                    ", VPerMonth='" + VPerMonth + '\'' +
                    ", VPerQuarter='" + VPerQuarter + '\'' +
                    ", VPerYear='" + VPerYear + '\'' +
                    ", MonthDetailsSet=" + MonthDetailsSet +
                    ", QuarterDetailsSet=" + QuarterDetailsSet +
                    ", YearDetailsSet=" + YearDetailsSet +
                    '}';
        }

        public static class MonthDetailsSet {
            @JsonProperty("results")
            List<MonthDetail> results = new ArrayList<>();

            public MonthDetailsSet() {
            }

            public MonthDetailsSet(List<MonthDetail> results) {
                this.results = results;
            }

            public List<MonthDetail> getResults() {
                return results;
            }

            public void setResults(List<MonthDetail> results) {
                this.results = results;
            }
        }

        public static class QuarterDetailsSet {

            @JsonProperty("results")
            List<QuarterDetail> results = new ArrayList<>();

            public QuarterDetailsSet() {
            }

            public QuarterDetailsSet(List<QuarterDetail> results) {
                this.results = results;
            }

            public List<QuarterDetail> getResults() {
                return results;
            }

            public void setResults(List<QuarterDetail> results) {
                this.results = results;
            }
        }

        public static class YearDetailsSet {

            @JsonProperty("results")
            List<YearDetail> results = new ArrayList<>();

            public YearDetailsSet() {
            }

            public YearDetailsSet(List<YearDetail> results) {
                this.results = results;
            }

            public List<YearDetail> getResults() {
                return results;
            }

            public void setResults(List<YearDetail> results) {
                this.results = results;
            }
        }



    }

}
