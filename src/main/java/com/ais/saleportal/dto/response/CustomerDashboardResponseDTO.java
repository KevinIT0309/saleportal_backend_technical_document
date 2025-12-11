package com.ais.saleportal.dto.response;

import com.ais.saleportal.domain.enumeration.UserStatus;
import com.ais.saleportal.domain.enumeration.UserType;
import com.ais.saleportal.util.SapDataExtractor;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDashboardResponseDTO {

    private CustomerInfo customerInfo;
    private Object data;
//    private Map<String, Object> d = new HashMap<>();


//    private CustomerRevenue customerRevenue;
//    private CustomerDebtRatio customerDebtRatio;
//    private CustomerVolume customerVolume;
//
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class CustomerInfo {

        private String firstName;
        private String lastName;
        private UserStatus userStatus;
        private String email;
        private String phone;

        private String sapCustomerPhoneNumber;
        private String sapCustomerTelephoneNumber;
        private String sapCustomerEmail;
        private String sapCustomerId;

        private String address;
        private String fsAvatarName;
        private SapCustomerInfoEmbedded sapCustomerInfoEmbedded;
        private List<SalePerson> salePersons = new ArrayList<>();
        private List<ContactPerson> contactPersons = new ArrayList<>();

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        @Builder
        public static class SapCustomerInfoEmbedded {
            private String Customer;
            private String Name1;
            private String Name2;
            private String Street;
            private String HouseNumber;
            private String PostalCode;
            private String City;
            private String Country;
            private String CountryDesc;
        }

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        @Builder
        public static class SalePerson {
            private String firstName;
            private String lastName;
            private UserStatus userStatus;
            private String email;
            private String phone;
            private String address;
            private String fsAvatarName;
        }

        @Data
        @NoArgsConstructor
        @AllArgsConstructor
        @Builder
        public static class ContactPerson {
            private String firstName;
            private String lastName;
            private UserStatus userStatus;
            private String email;
            private String phone;
            private String address;
            private String fsAvatarName;
        }

    }
//
//    @Data
//    @NoArgsConstructor
//    @AllArgsConstructor
//    @Builder
//    public static class CustomerRevenue {
//
//        @JsonProperty("Customer")
//        private String Kunnr;
//        @JsonProperty("Month_Revenue")
//        private String Monamt;
//        @JsonProperty("Quarter_Revenue")
//        private String Quaamt;
//        @JsonProperty("Year_Revenue")
//        private String Yeaamt;
//
//        @JsonProperty("Quahwaer")
//        private String Quahwaer;
//        @JsonProperty("Monhwaer")
//        private String Monhwaer;
//        @JsonProperty("Yeahwaer")
//        private String Yeahwaer;
//
//        @JsonProperty("MonthTarget")
//        private String MonthTarget;
//        @JsonProperty("QuartTarget")
//        private String QuartTarget;
//        @JsonProperty("YearTarget")
//        private String YearTarget;
//
//        @JsonProperty("PerMonth")
//        private String PerMonth;
//        @JsonProperty("PerQua")
//        private String PerQua;
//        @JsonProperty("PerYear")
//        private String PerYear;
//
//        @JsonProperty("TotalAmount")
//        private String TotalAmount;
//        @JsonProperty("TotalSo")
//        private String TotalSo;
//        @JsonProperty("Total_Revenue")
//        private String TotalRevenue;
//
//        @JsonProperty("Month_Detail_Set")
//        private MonthDetailsSet monthDetailsSet;
//
//        @JsonProperty("Quarter_Detail_Set")
//        private QuarterDetailsSet quarterDetailsSet;
//
//        @JsonProperty("Year_Detail_Set")
//        private YearDetailsSet yearDetailsSet;
//
//        @Data @NoArgsConstructor @AllArgsConstructor @Builder
//        public static class MonthDetailsSet {
//            private List<EntryMonth> results = new ArrayList<>();
//            @Data
//            @NoArgsConstructor
//            @AllArgsConstructor
//            @Builder
//            public static class EntryMonth {
//                @JsonProperty("MMon")
//                private String MMon;
//                @JsonProperty("MYear")
//                private String MYear;
//                @JsonProperty("MPreAmt")
//                private String MPreAmt;
//                @JsonProperty("MCurAmt")
//                private String MCurAmt;
//            }
//
//        }
//
//        @Data @NoArgsConstructor @AllArgsConstructor @Builder
//        public static class QuarterDetailsSet {
//            private List<EntryQuarter> results = new ArrayList<>();
//            @Data
//            @NoArgsConstructor
//            @AllArgsConstructor
//            @Builder
//            public static class EntryQuarter {
//                @JsonProperty("QQuarter")
//                private String QQuarter;
//                @JsonProperty("QYear")
//                private String QYear;
//                @JsonProperty("QPreAmt")
//                private String QPreAmt;
//                @JsonProperty("QCurAmt")
//                private String QCurAmt;
//            }
//        }
//
//        @Data @NoArgsConstructor @AllArgsConstructor @Builder
//        public static class YearDetailsSet {
//            private List<EntryYear> results = new ArrayList<>();
//            @Data
//            @NoArgsConstructor
//            @AllArgsConstructor
//            @Builder
//            public static class EntryYear {
//                @JsonProperty("YYear")
//                private String YYear;
//                @JsonProperty("YPreAmt")
//                private String YPreAmt;
//                @JsonProperty("YCurAmt")
//                private String YCurAmt;
//            }
//        }
//
//    }
//
//    @Data
//    @NoArgsConstructor
//    @AllArgsConstructor
//    @Builder
//    public static class CustomerDebtRatio {
//        @JsonProperty("TotalReceiable")
//        private String TotalReceiable;
//        @JsonProperty("Intime")
//        private String Intime;
//        @JsonProperty("Less30")
//        private String Less30;
//        @JsonProperty("Less90")
//        private String Less90;
//        @JsonProperty("More90")
//        private String More90;
//    }
//
//    @Data
//    @NoArgsConstructor
//    @AllArgsConstructor
//    @Builder
//    public static class CustomerVolume {
//
//        @JsonProperty("VolumeMonth")
//        private String VolumeMonth;
//
//        @JsonProperty("VolumeQuarter")
//        private String VolumeQuarter;
//
//        @JsonProperty("VolumeYear")
//        private String VolumeYear;
//
//        @JsonProperty("VMonthTarget")
//        private String VMonthTarget;
//
//        @JsonProperty("VQuarterTarget")
//        private String VQuarterTarget;
//
//        @JsonProperty("VYearTarget")
//        private String VYearTarget;
//
//        @JsonProperty("VPerMonth")
//        private String VPerMonth;
//
//        @JsonProperty("VPerQuarter")
//        private String VPerQuarter;
//
//        @JsonProperty("VPerYear")
//        private String VPerYear;
//
//    }

}
