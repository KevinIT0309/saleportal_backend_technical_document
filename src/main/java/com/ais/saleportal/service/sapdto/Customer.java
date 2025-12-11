package com.ais.saleportal.service.sapdto;

import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.ArrayList;
import java.util.List;

/**********************
 *  2021 AIS company  *
 **********************/
public class Customer {

    @JsonProperty("d")
    private Data d;

    public Customer(){}

    public Customer(Data d){this.d = d;}

    public Data getData(){
        return this.d;
    }
    public void setData(Data d){
        this.d = d;
    }

    public static class Data {

        @JsonProperty("results")
        private List<Entry> results = new ArrayList<>();

        public Data(){
        }
        public Data(List<Entry> results){
            this.results = results;
        }

        // =-=-=-= Getter =-=-=-= //
        public List<Entry> getResults(){
            return this.results;
        }
        // =-=-=-= Setter =-=-=-= //
        public void setResult(List<Entry> results){
            this.results = results;
        }

        public static class Entry {

            @JsonProperty("__metadata")
            private MetaData __metadata;

            @JsonProperty("Customer")
            private String Customer;
            @JsonProperty("Name1")
            private String Name1;
            @JsonProperty("Name2")
            private String Name2;
            @JsonProperty("Street")
            private String Street;
            @JsonProperty("HouseNumber")
            private String HouseNumber;
            @JsonProperty("PostalCode")
            private String PostalCode;
            @JsonProperty("City")
            private String City;
            @JsonProperty("Country")
            private String Country;
            @JsonProperty("CountryDesc")
            private String CountryDesc;


            public Entry(){
            }

            public Entry(MetaData __metadata, String Customer, String Name1, String Name2, String Street, String HouseNumber, String PostalCode, String City, String Country, String CountryDesc) {
                this.__metadata = __metadata;
                Customer = Customer;
                Name1 = Name1;
                Name2 = Name2;
                Street = Street;
                HouseNumber = HouseNumber;
                PostalCode = PostalCode;
                City = City;
                Country = Country;
                CountryDesc = CountryDesc;
            }

            public MetaData get__metadata() {
                return __metadata;
            }
            public void set__metadata(MetaData __metadata) {
                this.__metadata = __metadata;
            }

            public String getCustomer() {
                return Customer;
            }
            public void setCustomer(String Customer) {
                Customer = Customer;
            }

            public String getName1() {
                return Name1;
            }
            public void setName1(String Name1) {
                Name1 = Name1;
            }

            public String getName2() {
                return Name2;
            }
            public void setName2(String Name2) {
                Name2 = Name2;
            }

            public String getStreet() {
                return Street;
            }
            public void setStreet(String Street) {
                Street = Street;
            }

            public String getHouseNumber() {
                return HouseNumber;
            }
            public void setHouseNumber(String HouseNumber) {
                HouseNumber = HouseNumber;
            }

            public String getPostalCode() {
                return PostalCode;
            }
            public void setPostalCode(String PostalCode) {
                PostalCode = PostalCode;
            }

            public String getCity() {
                return City;
            }
            public void setCity(String City) {
                City = City;
            }

            public String getCountry() {
                return Country;
            }
            public void setCountry(String Country) {
                Country = Country;
            }

            public String getCountryDesc() {
                return CountryDesc;
            }
            public void setCountryDesc(String CountryDesc) {
                CountryDesc = CountryDesc;
            }

            @Override
            public String toString() {
                return "Entry{" +
                "__metadata=" + __metadata +
                ", Customer='" + Customer + '\'' +
                ", Name1='" + Name1 + '\'' +
                ", Name2='" + Name2 + '\'' +
                ", Street='" + Street + '\'' +
                ", HouseNumber='" + HouseNumber + '\'' +
                ", PostalCode='" + PostalCode + '\'' +
                ", City='" + City + '\'' +
                ", Country='" + Country + '\'' +
                ", CountryDesc='" + CountryDesc + '\'' +
                '}';
            }

        }

    }
}
