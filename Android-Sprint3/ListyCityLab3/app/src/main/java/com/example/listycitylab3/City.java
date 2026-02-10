package com.example.listycitylab3;

public class City {
    private String city;
    private String province;
    public City(String city, String province){
        this.city = city;
        this.province = province;
    }
    public String getCityName(){
        return this.city;
    }

    public String getProvinceName(){
        return this.province;
    }
    public void setCityName(String city) {
        this.city = city;
    }

    public void setProvinceName(String province) {
        this.province = province;
    }
}