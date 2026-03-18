/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tv_streaming;

import java.util.ArrayList;
import java.util.Scanner;
/**
 *
 * 
 */
public class Series {
     private ArrayList<SeriesModel> list = new ArrayList<>();

    public void addSeries(SeriesModel sub) {
        list.add(sub);
    }

    public SeriesModel findSeries(String id) {
        for (SeriesModel subject : list) {
            if (subject.getId().equals(id)) {
                return subject;
            }
        }
        return null;
    }

    public boolean updateSeries(String id, String name, String age, String episodes) {
        SeriesModel update = findSeries(id);

        if (update != null) {
            update.setName(name);
            update.setAge(age);
            update.setEpisodes(episodes);
            return true;
        }
        return false;
    }

    public boolean deleteSeries(String id) {
        SeriesModel remove = findSeries(id);

        if (remove != null) {
            list.remove(remove);
            return true;
        }
        return false;
    }

    public ArrayList<SeriesModel> getAllSeries() {
        return list;
    }
    
}
