import com.sun.nio.sctp.PeerAddressChangeNotification;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.sql.SQLException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

public class TestPersonne {
    private Personne p1;
    private Personne p2;
    private Personne p3;
    private Personne p4;

    @BeforeEach
    public void setUp()throws SQLException{
        DBConnection.setNomDB("testpersonne2");
        Personne.deleteTable();
        Personne.createTable();

        p1 = new Personne("Spielberg", "Steven");
        p2 = new Personne("Scott", "Ridley");
        p3 = new Personne("Kubrick", "Stanley");
        p4 = new Personne("Fincher", "David");

        p1.save();
        p2.save();
        p3.save();
        p4.save();
    }

    @AfterEach
    public void supp ()throws SQLException {
        Personne.deleteTable();
    }

    @Test
    public void testFindAll()throws SQLException{
        assertEquals(4,Personne.findAll().size());
    }

    @Test
    public void testFindById()throws SQLException{
        Personne p5 = Personne.findById(p2.getId());
        assertNotNull(p5);
        assertEquals("Scott",p5.getNom());
        assertEquals("Ridley", p5.getPrenom());
    }

    @Test
    public void testFindByIdInexistant()throws SQLException{
        assertNull(Personne.findById(20));
    }

    @Test

    public void testFindByName()throws SQLException{
        ArrayList<Personne> l = Personne.findByName("Kubrick");
        assertEquals(1, l.size());
        assertEquals("Stanley",l.get(0).getPrenom());
    }

    @Test
    public void testSaveNew() throws SQLException{
        Personne p6 = new Personne("A", "B");
        assertEquals(-1, p6.getId());
        p6.save();
        assertNotEquals(-1, p6.getId());
        assertEquals(5, Personne.findAll().size());
    }

    @Test
    public void testUpdate() throws SQLException{
        p1.setPrenom("Steve");
        p1.save();
        assertEquals(4,Personne.findAll().size());
        assertEquals("Steve", Personne.findById(p1.getId()).getPrenom());
    }

    @Test
    public void testDelete()throws SQLException{
        int ancienId = p3.getId();
        p3.delete();
        assertEquals(-1, p3.getId());
        assertNull(Personne.findById(ancienId));
        assertEquals(3,Personne.findAll().size());

    }
}
