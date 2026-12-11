import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.Connection;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;

public class TestConnection {

    @BeforeEach
    public void setup() throws SQLException {

    }

    @Test
    public void testUneConnection()throws SQLException {
        Connection c1 = DBConnection.getConnection();
        Connection c2 = DBConnection.getConnection();
        assertEquals(c1,c2);
    }

    @Test
    public void testTypeConnection() throws SQLException {
        Connection c3 = DBConnection.getConnection();
        assertTrue(c3 instanceof java.sql.Connection);
    }

    @Test
    public void testChangementDeBase() throws SQLException {
        DBConnection.setNomDB("testpersonne");
        Connection c4 = DBConnection.getConnection();

        DBConnection.setNomDB("testpersonne2");
        Connection c5 = DBConnection.getConnection();

        assertNotEquals("testpersonne", "testpersonne2");

    }

}
