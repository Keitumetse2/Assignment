/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tv_streaming;

/**
 *
 * 
 */
public class SeriesModel {
   public String seriesid;
    public String seriesname;
    public String seriesage;
    public String seriesNumberOfepisodes;

    public SeriesModel(String id, String name, String age, String episodes) {
        this.seriesid = id;
        this.seriesname = name;
        this.seriesage = age;
        this.seriesNumberOfepisodes = episodes;
    }

    public String getId() { return seriesid; }
    public String getName() { return seriesname; }
    public String getAge() { return seriesage; }
    public String getEpisodes() { return seriesNumberOfepisodes; }

    public void setName(String name) { this.seriesname = name; }
    public void setAge(String age) { this.seriesage = age; }
    public void setEpisodes(String episodes) { this.seriesNumberOfepisodes = episodes; }

    @Override
    public String toString() {
        return "--------------------------------\n" +
               "SERIES ID: " + seriesid + "\n" +
               "SERIES NAME: " + seriesname + "\n" +
               "SERIES AGE RESTRICTION: " + seriesage + "\n" +
               "NUMBER OF EPISODES: " + seriesNumberOfepisodes + "\n" +
               "--------------------------------";
    }
   
    
    
}
