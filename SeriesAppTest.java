import com.mycompany.prog6112_practicalassignment.PROG6112_PracticalAssignment;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class SeriesAppTest {

    @BeforeEach
    public void setUp() {
        
        PROG6112_PracticalAssignment.addSeries("101", "Extreme Sports", "12", "10");
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        boolean result = PROG6112_PracticalAssignment.isValidAge("10");
        assertTrue(result, "Age of 10 should be considered valid");
    }

    @Test
    public void TestSeriesAgeRestriction_SeriesAgeInValid() {
        boolean result = PROG6112_PracticalAssignment.isValidAge("32");
        assertFalse(result, "Age of 32 should be considered invalid");
    }

    @Test
    public void TestSearchSeries() {
        SeriesModel result = PROG6112_PracticalAssignment.searchSeriesById("101");
        assertNotNull(result, "Series with id 101 should be found");
        assertEquals("Extreme Sports", result.SeriesName);
        assertEquals("12", result.SeriesAge);
        assertEquals("10", result.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel result = PROG6112_PracticalAssignment.searchSeriesById("999");
        assertNull(result, "Series with id 999 should not exist");
    }

    @Test
    public void TestUpdateSeries() {
        boolean updated = PROG6112_PracticalAssignment.updateSeries("101", "Extreme Sports 2025", "10", "12");
        assertTrue(updated, "Update should succeed for an existing series id");

        SeriesModel result = PROG6112_PracticalAssignment.searchSeriesById("101");
        assertEquals("Extreme Sports 2025", result.SeriesName);
        assertEquals("10", result.SeriesAge);
        assertEquals("12", result.SeriesNumberOfEpisodes);
    }

    @Test
    public void TestDeleteSeries() {
        boolean deleted = PROG6112_PracticalAssignment.deleteSeries("101");
        assertTrue(deleted, "Delete should succeed for an existing series id");
        assertNull(PROG6112_PracticalAssignment.searchSeriesById("101"), "Series should no longer be found after deletion");
    }

    @Test
    public void TestDeleteSeries_SeriesNotFound() {
        boolean deleted = PROG6112_PracticalAssignment.deleteSeries("999");
        assertFalse(deleted, "Delete should fail for a non-existent series id");
        assertNotNull(PROG6112_PracticalAssignment.searchSeriesById("101"), "Existing series should remain unaffected");
    }
}
