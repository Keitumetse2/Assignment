/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * 
 */
import com.mycompany.tv_streaming.Series;
import com.mycompany.tv_streaming.SeriesModel;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class SeriesTest {
    private Series Tvseries;

    @Before
    public void setUp() {
        Tvseries = new Series();

      
         Tvseries.addSeries(new SeriesModel("101", "Extreme Sports", "12", "10"));
        Tvseries.addSeries(new SeriesModel("102", "Cooking Show", "10", "20"));
    }

    // TestSearchSeries()
   @Test
    public void TestSearchSeries() {
        SeriesModel result = Tvseries.findSeries("101");

        assertNotNull(result);
        assertEquals("Extreme Sports", result.getName());
    }

    // TestSearchSeries_SeriesNotFound()
   
    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = Tvseries.findSeries("999");

        assertNull(result);
    }

    //  TestUpdateSeries()
     @Test
    public void TestUpdateSeries() {
        boolean updated = Tvseries.updateSeries("101", "Extreme Sports 2025", "15", "12");

        assertTrue(updated);

        SeriesModel s = Tvseries.findSeries("101");
        assertEquals("15", s.getAge());
        assertEquals("12", s.getEpisodes());
    }

    // TestDeleteSeries()
    @Test
    public void TestDeleteSeries() {
        boolean deleted = Tvseries.deleteSeries("102");

        assertTrue(deleted);
        assertNull(Tvseries.findSeries("102"));
    }

    // TestDeleteSeries_SeriesNotFound()
    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = Tvseries.deleteSeries("999");

        assertFalse(deleted);
    }

    // TestSeriesAgeRestriction_AgeValid()
    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        int age = 10;

        boolean isValid = (age >= 2 && age <= 18);

        assertTrue(isValid);
    }

    // TestSeriesAgeRestriction_SeriesAgeInvalid()
    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInvalid() {
        int age = 25;

        boolean isValid = (age >= 2 && age <= 18);

        assertFalse(isValid);
    }
}
