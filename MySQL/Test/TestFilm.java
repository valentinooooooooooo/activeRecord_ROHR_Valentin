import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class TestFilm {
    @BeforeEach
    public void setUp(){
        DBConnection.setNomDB("testpersonne");
    }
    @Test
    public void testFindById()throws SQLException{
        Film f = Film.findById(1);
        assertNotNull(f);
        assertEquals(1,f.getId());
    }

    @Test
    public void testFindByIdInexistant()throws SQLException{
        assertNull(Film.findById(25));
    }

    @Test
    public void testGetRealisateur()throws SQLException{
        Film f = Film.findById(1);
        Personne p = f.getRealisateur();
        assertNotNull(p);
    }
}
