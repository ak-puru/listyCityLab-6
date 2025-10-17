package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * this class holds our city type objects
 */

public class CityList {
    private List<City> cities = new ArrayList<>();


    /**
     * this method adds a city type object to the cities list
     * @param c: the object to add
     * //@throw: IllegalArgumentException if it already exists
     */
    public void add(City c){
        if(cities.contains(c)){
            throw new IllegalArgumentException();

        }
        cities.add(c);
    }

    /**
     * this method returns a sorted list of all cities currently in the list.
     * @return a sorted List of City objects
     */
    public List<City> getCities(){
        List<City> list = cities;
        Collections.sort(list);

        return list;
    }

    /**
     * this method checks whether a city exists in the list.
     * @param c = The city to check.
     * @return true if the city exists in the list, otherwise false.
     */
    public boolean hasCity(City c){
        return cities.contains(c);
    }

    /**
     * this method deletes a city if it exists in the list.
     * @param c The city to delete.
     * @throws IllegalArgumentException if the city does not exist in the list.
     */
    public void delete(City c){
        if (!cities.contains(c)){
            throw new IllegalArgumentException();
        }

        cities.remove(c);
    }

    /**
     * this method returns the number of cities in the list.
     * @return The total count of cities.
     */
    public int countCities(){
        return cities.size();
    }

}
