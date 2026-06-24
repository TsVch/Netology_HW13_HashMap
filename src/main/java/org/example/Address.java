package org.example;

import java.util.Objects;

public class Address {
    protected String country;
    protected String city;

    public Address(String country, String city){
        this.country = country;
        this.city = city;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj==null || obj.getClass() != this.getClass()){
            return false;
        }
        Address a = (Address) obj;
        return country.equals(a.country) && city.equals(a.city);
    }

    @Override
    public int hashCode() {
        return Objects.hash(country,city);
    };
}
