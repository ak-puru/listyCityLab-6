package com.example.listycity;

/**
 * This is a class that defines a city.
 */
public class City implements Comparable{
    private String city;
    private String province;

    /**
     * this method creates a new City with specified name and province.
     * @param city the name of the city
     * @param province the name of the province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;

    }

    /**
     * this method returns the city
     * @return the city
     */
    public String getCity(){
        return city;
    }

    /**
     * this method sets the city
     * @param city the value of city to set to
     */
    public void setCity(String city){
        this.city = city;
    }

    /**
     * this method returns the province
     * @return the province
     */
    public String getProvince(){
        return province;
    }

    /**
     * this method sets the province
     * @param province the value of province to set to
     */
    public void setProvince(String province){
        this.province = province;
    }


    /** This method compares cities based on city name field
     * @param o the object to compare with
     * @return -1 if the caller is greater than the city name field of called city
     */
    @Override
    public int compareTo(Object o) {
        City city = (City)o; //typecasting
        return this.city.compareTo(city.getCity());
    }


    /**
     * this method checks if 2 City objects are equal based on the city and province names
     * @param o The object to compare with
     * @return true if both city and province names are equal, otherwise false
     */
    @Override
    public boolean equals(Object o){
        if (o == null || getClass() != o.getClass()){
            return false;
        }
        if (this == o){
            return true;
        }
        City cityEquals = (City) o;

        return city.equals(cityEquals.city) && province.equals(cityEquals.province);

    }

    /**
     * this method returns a hash code value
     * @return hash code based on city and province
     */
    public int hashCode(){
        return city.hashCode() + province.hashCode();
    }
}
