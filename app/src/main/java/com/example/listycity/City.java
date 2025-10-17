package com.example.listycity;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable{
    private String city;
    private String province;
    City(String city, String province){
        this.city = city;
        this.province = province;
    }
    String getCityName(){
        return this.city;
    }

    String getProvinceName(){
        return this.province;
    }

    @Override
    public int compareTo(Object o) {
        City city = (City) o; //typecast opject o to a city type
        return this.city.compareTo(city.getCityName());
    }

    // do I need this overwriting?
    /*
    @Override
    public Boolean equals(Object o) {
        City city = (City) o;
        return city.getCityName() == this.getCityName();
    }
     */


}
